package com.bluewall.customer.service;

import com.bluewall.customer.dto.UpdateProfileRequest;
import com.bluewall.customer.dto.UserProfileDTO;
import com.bluewall.customer.entity.User;
import com.bluewall.customer.entity.UserProfile;
import com.bluewall.customer.repository.UserProfileRepository;
import com.bluewall.customer.repository.UserRepository;
import com.bluewall.customer.exception.BusinessException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class UserService {

    @Inject
    UserRepository userRepository;

    @Inject
    UserProfileRepository profileRepository;

    public UserProfileDTO getProfile(String userId) {
        User user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        UserProfile profile = profileRepository.findByUserId(userId)
                .orElse(null);

        // Manually create DTO without builder
        UserProfileDTO dto = new UserProfileDTO();
        dto.setUserId(user.getUserId());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        dto.setFirstName(profile != null ? profile.getFirstName() : null);
        dto.setLastName(profile != null ? profile.getLastName() : null);
        dto.setDob(profile != null ? profile.getDob() : null);
        dto.setGender(profile != null ? (profile.getGender() != null ? profile.getGender().name() : null) : null);
        dto.setPreferredLanguage(profile != null ? profile.getPreferredLanguage() : null);
        dto.setMarketingOptIn(profile != null ? profile.getMarketingOptIn() : null);
        dto.setEmailVerified(user.getEmailVerified());
        dto.setPhoneVerified(user.getPhoneVerified());

        return dto;
    }

    @Transactional
    public UserProfileDTO updateProfile(String userId, UpdateProfileRequest request) {
        User user = userRepository.findByIdOptional(userId)
                .orElseThrow(() -> new BusinessException("User not found"));

        UserProfile profile = profileRepository.findByUserId(userId)
                .orElseGet(() -> {
                    UserProfile newProfile = new UserProfile();
                    newProfile.setUserId(userId);
                    newProfile.setUser(user);
                    return newProfile;
                });

        if (request.getFirstName() != null) {
            profile.setFirstName(request.getFirstName());
        }
        if (request.getLastName() != null) {
            profile.setLastName(request.getLastName());
        }
        if (request.getDob() != null) {
            profile.setDob(request.getDob());
        }
        if (request.getGender() != null) {
            profile.setGender(UserProfile.Gender.valueOf(request.getGender().toUpperCase()));
        }
        if (request.getPreferredLanguage() != null) {
            profile.setPreferredLanguage(request.getPreferredLanguage());
        }
        if (request.getMarketingOptIn() != null) {
            profile.setMarketingOptIn(request.getMarketingOptIn());
        }

        profileRepository.persist(profile);

        return getProfile(userId);
    }
}
