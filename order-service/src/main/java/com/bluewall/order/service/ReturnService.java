package com.bluewall.order.service;

import com.bluewall.order.dto.ReturnOrderRequest;
import com.bluewall.order.dto.ReturnOrderRequest.ReturnItem;
import com.bluewall.order.entity.Return;
import com.bluewall.order.entity.Return.ReturnStatus;
import com.bluewall.order.entity.Return.ReasonCode;
import com.bluewall.order.repository.ReturnRepository;
import com.bluewall.order.repository.OrderRepository;
import com.bluewall.order.exception.BusinessException;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

import java.util.List;

@ApplicationScoped
public class ReturnService {

    @Inject
    ReturnRepository returnRepository;

    @Inject
    OrderRepository orderRepository;

    public Return createReturn(String userId, String orderId, ReturnOrderRequest request) {
        // Validate order exists
        orderRepository.findByIdOptional(orderId)
                .orElseThrow(() -> new BusinessException("Order not found"));

        // Create new return entity
        Return ret = new Return();
        ret.setOrderId(orderId);
        ret.setUserId(userId);
        ret.setReasonCode(mapReason(request.getReason()));
        ret.setStatus(ReturnStatus.REQUESTED);

        // Save return
        returnRepository.persist(ret);
        return ret;
    }

    public List<Return> getUserReturns(String userId) {
        return returnRepository.findByUserId(userId);
    }

    private ReasonCode mapReason(String reason) {
        try {
            return ReasonCode.valueOf(reason.toUpperCase());
        } catch (IllegalArgumentException e) {
            return ReasonCode.OTHER;
        }
    }
}
