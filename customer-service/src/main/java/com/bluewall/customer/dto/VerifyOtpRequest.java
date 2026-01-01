package com.bluewall.customer.dto;

import jakarta.validation.constraints.NotBlank;

public class VerifyOtpRequest {

    @NotBlank(message = "Phone or email is required")
    private String identifier;

    @NotBlank(message = "OTP is required")
    private String otp;

    public VerifyOtpRequest() {
    }

    public VerifyOtpRequest(String identifier, String otp) {
        this.identifier = identifier;
        this.otp = otp;
    }

    // Getters
    public String getIdentifier() {
        return identifier;
    }

    public String getOtp() {
        return otp;
    }

    // Setters
    public void setIdentifier(String identifier) {
        this.identifier = identifier;
    }

    public void setOtp(String otp) {
        this.otp = otp;
    }
}
