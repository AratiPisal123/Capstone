package com.bluewall.order.service;

import com.bluewall.order.dto.PaymentDTO;
import com.bluewall.order.entity.Payment;
import com.bluewall.order.exception.BusinessException;
import com.bluewall.order.repository.PaymentRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PaymentService {

    @Inject
    PaymentRepository paymentRepository;

    public List<PaymentDTO> getOrderPayments(String orderId) {
        List<Payment> payments = paymentRepository.findByOrderId(orderId);
        List<PaymentDTO> dtos = new ArrayList<>();
        for (Payment payment : payments) {
            dtos.add(toDTO(payment));
        }
        return dtos;
    }

    @Transactional
    public PaymentDTO capturePayment(String paymentId) {
        Payment payment = paymentRepository.findByIdOptional(paymentId)
                .orElseThrow(() -> new BusinessException("Payment not found"));

        payment.setStatus(Payment.PaymentStatus.CAPTURED);
        payment.setCapturedAt(LocalDateTime.now());

        paymentRepository.persist(payment);

        return toDTO(payment);
    }

    private PaymentDTO toDTO(Payment payment) {
        PaymentDTO dto = new PaymentDTO();
        dto.setPaymentId(payment.getPaymentId());
        dto.setOrderId(payment.getOrderId());
        dto.setProvider(payment.getProvider() != null ? payment.getProvider().name() : null);
        dto.setProviderTxnId(payment.getProviderTxnId());
        dto.setStatus(payment.getStatus() != null ? payment.getStatus().name() : null);
        dto.setAmount(payment.getAmount());
        dto.setCurrency(payment.getCurrency());
        dto.setCreatedAt(payment.getCreatedAt());
        dto.setCapturedAt(payment.getCapturedAt());
        return dto;
    }
}
