package com.bluewall.order.dto;

import java.time.LocalDate;

public class UploadPrescriptionRequest {

    private String doctorName;
    private String doctorRegistrationNo;
    private LocalDate prescriptionDate;
    private String fileUrl;
    private LocalDate validUntil;

    public UploadPrescriptionRequest() {
    }

    public String getDoctorName() {
        return doctorName;
    }

    public void setDoctorName(String doctorName) {
        this.doctorName = doctorName;
    }

    public String getDoctorRegistrationNo() {
        return doctorRegistrationNo;
    }

    public void setDoctorRegistrationNo(String doctorRegistrationNo) {
        this.doctorRegistrationNo = doctorRegistrationNo;
    }

    public LocalDate getPrescriptionDate() {
        return prescriptionDate;
    }

    public void setPrescriptionDate(LocalDate prescriptionDate) {
        this.prescriptionDate = prescriptionDate;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public LocalDate getValidUntil() {
        return validUntil;
    }

    public void setValidUntil(LocalDate validUntil) {
        this.validUntil = validUntil;
    }
}
