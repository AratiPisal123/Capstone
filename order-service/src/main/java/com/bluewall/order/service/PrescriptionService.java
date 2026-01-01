package com.bluewall.order.service;

import com.bluewall.order.dto.PrescriptionDTO;
import com.bluewall.order.dto.UploadPrescriptionRequest;
import com.bluewall.order.entity.Prescription;
import com.bluewall.order.exception.BusinessException;
import com.bluewall.order.repository.PrescriptionRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PrescriptionService {

    @Inject
    PrescriptionRepository prescriptionRepository;

    public List<PrescriptionDTO> getUserPrescriptions(String userId) {
        List<Prescription> prescriptions = prescriptionRepository.findByUserId(userId);
        List<PrescriptionDTO> dtos = new ArrayList<>();
        for (Prescription prescription : prescriptions) {
            dtos.add(toDTO(prescription));
        }
        return dtos;
    }

    @Transactional
    public PrescriptionDTO uploadPrescription(String userId, UploadPrescriptionRequest request) {
        Prescription prescription = new Prescription();
        prescription.setUserId(userId);
        prescription.setDoctorName(request.getDoctorName());
        prescription.setDoctorRegistrationNo(request.getDoctorRegistrationNo());
        prescription.setPrescriptionDate(request.getPrescriptionDate());
        prescription.setFileUrl(request.getFileUrl());
        prescription.setValidUntil(request.getValidUntil());
        prescription.setStatus(Prescription.PrescriptionStatus.UPLOADED);

        prescriptionRepository.persist(prescription);

        return toDTO(prescription);
    }

    @Transactional
    public void deletePrescription(String userId, String prescriptionId) {
        Prescription prescription = prescriptionRepository.findByIdOptional(prescriptionId)
                .orElseThrow(() -> new BusinessException("Prescription not found"));

        if (!prescription.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        prescriptionRepository.delete(prescription);
    }

    private PrescriptionDTO toDTO(Prescription prescription) {
        PrescriptionDTO dto = new PrescriptionDTO();
        dto.setPrescriptionId(prescription.getPrescriptionId());
        dto.setUserId(prescription.getUserId());
        dto.setDoctorName(prescription.getDoctorName());
        dto.setDoctorRegistrationNo(prescription.getDoctorRegistrationNo());
        dto.setPrescriptionDate(prescription.getPrescriptionDate());
        dto.setFileUrl(prescription.getFileUrl());
        dto.setStatus(prescription.getStatus() != null ? prescription.getStatus().name() : null);
        dto.setReviewNotes(prescription.getReviewNotes());
        dto.setValidUntil(prescription.getValidUntil());
        dto.setCreatedAt(prescription.getCreatedAt());
        dto.setUpdatedAt(prescription.getUpdatedAt());
        return dto;
    }
}
