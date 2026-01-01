package com.bluewall.customer.service;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class OtpService {

    // In-memory storage for OTPs: identifier -> OTPEntry
    private final Map<String, OtpEntry> otpStore = new ConcurrentHashMap<>();

    private final Random random = new Random();

    private static final int OTP_LENGTH = 6; // 6-digit OTP
    private static final int OTP_EXPIRATION_MINUTES = 5; // OTP valid for 5 minutes

    /**
     * Generates a 6-digit OTP for the given identifier (email or phone)
     */
    public String generateOtp(String identifier) {
        String otp = String.format("%06d", random.nextInt(1000000)); // 000000 - 999999
        LocalDateTime expiryTime = LocalDateTime.now().plusMinutes(OTP_EXPIRATION_MINUTES);

        otpStore.put(identifier, new OtpEntry(otp, expiryTime));
        return otp;
    }

    /**
     * Verifies if the provided OTP is correct and not expired
     */
    public boolean verifyOtp(String identifier, String otp) {
        OtpEntry entry = otpStore.get(identifier);

        if (entry == null) {
            return false; // no OTP generated for this identifier
        }

        // Check expiration
        if (entry.getExpiryTime().isBefore(LocalDateTime.now())) {
            otpStore.remove(identifier); // remove expired OTP
            return false;
        }

        // Check OTP match
        boolean isValid = entry.getOtp().equals(otp);

        if (isValid) {
            otpStore.remove(identifier); // OTP used successfully, remove it
        }

        return isValid;
    }

    /**
     * Inner class to store OTP and its expiry time
     */
    private static class OtpEntry {

        private final String otp;
        private final LocalDateTime expiryTime;

        public OtpEntry(String otp, LocalDateTime expiryTime) {
            this.otp = otp;
            this.expiryTime = expiryTime;
        }

        public String getOtp() {
            return otp;
        }

        public LocalDateTime getExpiryTime() {
            return expiryTime;
        }
    }
}
