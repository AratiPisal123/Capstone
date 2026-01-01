package com.bluewall.customer.dto;

import java.time.LocalDate;

public class UserProfileDTO {

    private String userId;
    private String email;
    private String phone;
    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String gender;
    private String preferredLanguage;
    private Boolean marketingOptIn;
    private Boolean emailVerified;
    private Boolean phoneVerified;

    // Default constructor
    public UserProfileDTO() {
    }

    // All-args constructor
    public UserProfileDTO(String userId, String email, String phone,
            String firstName, String lastName, LocalDate dob,
            String gender, String preferredLanguage, Boolean marketingOptIn,
            Boolean emailVerified, Boolean phoneVerified) {
        this.userId = userId;
        this.email = email;
        this.phone = phone;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.gender = gender;
        this.preferredLanguage = preferredLanguage;
        this.marketingOptIn = marketingOptIn;
        this.emailVerified = emailVerified;
        this.phoneVerified = phoneVerified;
    }

    // Getters
    public String getUserId() {
        return userId;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public LocalDate getDob() {
        return dob;
    }

    public String getGender() {
        return gender;
    }

    public String getPreferredLanguage() {
        return preferredLanguage;
    }

    public Boolean getMarketingOptIn() {
        return marketingOptIn;
    }

    public Boolean getEmailVerified() {
        return emailVerified;
    }

    public Boolean getPhoneVerified() {
        return phoneVerified;
    }

    // Setters
    public void setUserId(String userId) {
        this.userId = userId;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public void setDob(LocalDate dob) {
        this.dob = dob;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public void setPreferredLanguage(String preferredLanguage) {
        this.preferredLanguage = preferredLanguage;
    }

    public void setMarketingOptIn(Boolean marketingOptIn) {
        this.marketingOptIn = marketingOptIn;
    }

    public void setEmailVerified(Boolean emailVerified) {
        this.emailVerified = emailVerified;
    }

    public void setPhoneVerified(Boolean phoneVerified) {
        this.phoneVerified = phoneVerified;
    }
}
