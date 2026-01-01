package com.bluewall.order.repository;

import com.bluewall.order.entity.Prescription;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import io.quarkus.panache.common.Sort;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;

@ApplicationScoped
public class PrescriptionRepository implements PanacheRepositoryBase<Prescription, String> {

    public List<Prescription> findByUserId(String userId) {
        return list("userId = ?1", Sort.descending("createdAt"), userId);
    }

    public List<Prescription> findByUserIdAndStatus(String userId, Prescription.PrescriptionStatus status) {
        return list("userId = ?1 AND status = ?2", Sort.descending("createdAt"), userId, status);
    }

    public long countByUserIdAndStatus(String userId, Prescription.PrescriptionStatus status) {
        return count("userId = ?1 AND status = ?2", userId, status);
    }
}
