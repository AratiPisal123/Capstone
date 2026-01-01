package com.bluewall.order.repository;

import com.bluewall.order.entity.Product;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class ProductRepository implements PanacheRepositoryBase<Product, String> {

    public Optional<Product> findBySku(String sku) {
        return find("sku", sku).firstResultOptional();
    }

    public List<Product> findByCategoryId(String categoryId) {
        return list("categoryId = ?1 AND isActive = true", categoryId);
    }

    public List<Product> findByPrescriptionRequired(Boolean required) {
        return list("prescriptionRequired = ?1 AND isActive = true", required);
    }

    public List<Product> searchByName(String keyword) {
        return list("LOWER(name) LIKE ?1 AND isActive = true",
                "%" + keyword.toLowerCase() + "%");
    }
}
