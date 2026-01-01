package com.bluewall.customer.dto;

import java.time.LocalDate;

public class UpdateProfileRequest {

    private String firstName;
    private String lastName;
    private LocalDate dob;
    private String gender;
    private String preferredLanguage;
    private Boolean marketingOptIn;

    public UpdateProfileRequest() {
    }

    public UpdateProfileRequest(String firstName, String lastName, LocalDate dob,
            String gender, String preferredLanguage, Boolean marketingOptIn) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.dob = dob;
        this.gender = gender;
        this.preferredLanguage = preferredLanguage;
        this.marketingOptIn = marketingOptIn;
    }

    // Getters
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

    // Setters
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
}
