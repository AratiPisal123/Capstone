package com.bluewall.customer.service;

import com.bluewall.customer.dto.AuthResponse;
import com.bluewall.customer.dto.LoginRequest;
import com.bluewall.customer.dto.RegisterRequest;
import com.bluewall.customer.entity.AuthSession;
import com.bluewall.customer.entity.User;
import com.bluewall.customer.entity.UserProfile;
import com.bluewall.customer.exception.BusinessException;
import com.bluewall.customer.repository.AuthSessionRepository;
import com.bluewall.customer.repository.UserProfileRepository;
import com.bluewall.customer.repository.UserRepository;
import com.bluewall.customer.util.JwtUtil;
import io.quarkus.elytron.security.common.BcryptUtil;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import org.eclipse.microprofile.config.inject.ConfigProperty;

import java.time.LocalDateTime;

@ApplicationScoped
public class AuthService {

    @Inject
    UserRepository userRepository;

    @Inject
    UserProfileRepository profileRepository;

    @Inject
    AuthSessionRepository sessionRepository;

    @Inject
    JwtUtil jwtUtil;

    @ConfigProperty(name = "app.jwt.expiration")
    Long jwtExpiration;

    @Transactional
    public AuthResponse register(RegisterRequest request) {

        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email already registered");
        }
        if (request.getPhone() != null && userRepository.existsByPhone(request.getPhone())) {
            throw new BusinessException("Phone number already registered");
        }

        // Create user
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPhone(request.getPhone());
        user.setPasswordHash(BcryptUtil.bcryptHash(request.getPassword()));
        user.setIsActive(true);
        user.setEmailVerified(false);
        user.setPhoneVerified(false);

        userRepository.persist(user);

        // Create profile
        UserProfile profile = new UserProfile();
        profile.setUser(user);
        profile.setUserId(user.getUserId());
        profile.setFirstName(request.getFirstName());
        profile.setLastName(request.getLastName());
        profile.setDob(request.getDob());

        if (request.getGender() != null) {
            profile.setGender(UserProfile.Gender.valueOf(request.getGender().toUpperCase()));
        }

        profile.setPreferredLanguage(request.getPreferredLanguage() != null ? request.getPreferredLanguage() : "en-IN");
        profile.setMarketingOptIn(request.getMarketingOptIn() != null ? request.getMarketingOptIn() : false);

        profileRepository.persist(profile);

        // Generate token
        String token = jwtUtil.generateToken(user.getUserId(), user.getEmail());
        createSession(user.getUserId(), null, null);

        // Build response without Lombok
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUserId(user.getUserId());
        response.setEmail(user.getEmail());
        response.setFirstName(profile.getFirstName());
        response.setLastName(profile.getLastName());
        response.setExpiresIn(jwtExpiration);

        return response;
    }

    @Transactional
    public AuthResponse login(LoginRequest request) {
        User user = userRepository.findByEmailOrPhone(request.getEmailOrPhone())
                .orElseThrow(() -> new BusinessException("Invalid credentials"));

        // Check password
        if (!BcryptUtil.matches(request.getPassword(), user.getPasswordHash())) {
            throw new BusinessException("Invalid credentials");
        }

        // Check if active
        if (!user.getIsActive()) {
            throw new BusinessException("Account is deactivated");
        }

        // Update last login
        user.setLastLoginAt(LocalDateTime.now());
        userRepository.persist(user);

        UserProfile profile = profileRepository.findByUserId(user.getUserId()).orElse(null);

        // Generate token
        String token = jwtUtil.generateToken(user.getUserId(), user.getEmail());
        createSession(user.getUserId(), null, null);

        // Build response without Lombok
        AuthResponse response = new AuthResponse();
        response.setToken(token);
        response.setUserId(user.getUserId());
        response.setEmail(user.getEmail());
        response.setFirstName(profile != null ? profile.getFirstName() : null);
        response.setLastName(profile != null ? profile.getLastName() : null);
        response.setExpiresIn(jwtExpiration);

        return response;
    }

    @Transactional
    public void logout(String userId, String sessionId) {
        if (sessionId != null) {
            sessionRepository.revokeSession(sessionId);
        }
    }

    private void createSession(String userId, String ipAddress, String userAgent) {
        AuthSession session = new AuthSession();
        session.setUserId(userId);
        session.setIpAddress(ipAddress);
        session.setUserAgent(userAgent);
        session.setExpiresAt(LocalDateTime.now().plusSeconds(jwtExpiration / 1000));
        sessionRepository.persist(session);
    }
}
