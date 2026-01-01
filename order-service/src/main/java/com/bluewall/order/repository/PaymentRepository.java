package com.bluewall.order.repository;

import com.bluewall.order.entity.Payment;
import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PaymentRepository implements PanacheRepositoryBase<Payment, String> {

    public List<Payment> findByOrderId(String orderId) {
        return list("orderId", orderId);
    }

    public Optional<Payment> findByProviderTxnId(String providerTxnId) {
        return find("providerTxnId", providerTxnId).firstResultOptional();
    }
}
