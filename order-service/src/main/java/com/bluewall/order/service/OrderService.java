package com.bluewall.order.service;

import com.bluewall.order.dto.CreateOrderRequest;
import com.bluewall.order.dto.OrderDTO;
import com.bluewall.order.dto.OrderItemDTO;
import com.bluewall.order.entity.*;
import com.bluewall.order.exception.BusinessException;
import com.bluewall.order.repository.*;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class OrderService {

    @Inject
    private OrderRepository orderRepository;

    @Inject
    private OrderItemRepository orderItemRepository;

    @Inject
    private CartRepository cartRepository;

    @Inject
    private CartItemRepository cartItemRepository;

    @Inject
    private ProductRepository productRepository;

    @Inject
    private PaymentRepository paymentRepository;

    public List<OrderDTO> getUserOrders(String userId) {
        List<Order> orders = orderRepository.findByUserId(userId);
        List<OrderDTO> dtos = new ArrayList<>();
        for (Order order : orders) {
            dtos.add(toDTO(order));
        }
        return dtos;
    }

    public OrderDTO getOrderById(String userId, String orderId) {
        Order order = orderRepository.findByIdOptional(orderId)
                .orElseThrow(() -> new BusinessException("Order not found"));
        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }
        return toDTO(order);
    }

    @Transactional
    public OrderDTO createOrder(String userId, CreateOrderRequest request) {
        Cart cart = cartRepository.findActiveByUserId(userId)
                .orElseThrow(() -> new BusinessException("Cart is empty"));

        List<CartItem> cartItems = cartItemRepository.findByCartId(cart.getCartId());
        if (cartItems.isEmpty()) {
            throw new BusinessException("Cart is empty");
        }

        BigDecimal subtotal = BigDecimal.ZERO;
        for (CartItem item : cartItems) {
            subtotal = subtotal.add(item.getUnitPriceSnapshot()
                    .multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        BigDecimal tax = subtotal.multiply(new BigDecimal("0.18"));
        BigDecimal total = subtotal.add(tax);

        Order order = new Order();
        order.setUserId(userId);
        order.setStatus(Order.OrderStatus.PENDING);
        order.setSubtotalAmount(subtotal);
        order.setTaxAmount(tax);
        order.setShippingAmount(BigDecimal.ZERO);
        order.setDiscountAmount(BigDecimal.ZERO);
        order.setTotalAmount(total);
        order.setShippingAddressId(request.getShippingAddressId());
        order.setBillingAddressId(request.getBillingAddressId() != null
                ? request.getBillingAddressId() : request.getShippingAddressId());

        orderRepository.persist(order);

        for (CartItem cartItem : cartItems) {
            Product product = productRepository.findByIdOptional(cartItem.getProductId()).orElse(null);

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);
            orderItem.setProductId(cartItem.getProductId());
            orderItem.setProductNameSnapshot(product != null ? product.getName() : "");
            orderItem.setUnitPrice(cartItem.getUnitPriceSnapshot());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setTaxRate(new BigDecimal("18.00"));
            orderItem.setTotalLineAmount(cartItem.getUnitPriceSnapshot()
                    .multiply(BigDecimal.valueOf(cartItem.getQuantity())));

            orderItemRepository.persist(orderItem);
        }

        cart.setStatus(Cart.CartStatus.CONVERTED);
        cartRepository.persist(cart);

        return toDTO(order);
    }

    @Transactional
    public void cancelOrder(String userId, String orderId) {
        Order order = orderRepository.findByIdOptional(orderId)
                .orElseThrow(() -> new BusinessException("Order not found"));

        if (!order.getUserId().equals(userId)) {
            throw new BusinessException("Unauthorized access");
        }

        if (order.getStatus() == Order.OrderStatus.SHIPPED
                || order.getStatus() == Order.OrderStatus.DELIVERED) {
            throw new BusinessException("Cannot cancel order in current status");
        }

        order.setStatus(Order.OrderStatus.CANCELLED);
        orderRepository.persist(order);
    }

    private OrderDTO toDTO(Order order) {
        List<OrderItem> items = orderItemRepository.findByOrderId(order.getOrderId());
        List<OrderItemDTO> itemDTOs = new ArrayList<>();

        for (OrderItem item : items) {
            OrderItemDTO dto = new OrderItemDTO();
            dto.setOrderItemId(item.getOrderItemId());
            dto.setProductId(item.getProductId());
            dto.setProductName(item.getProductNameSnapshot());
            dto.setUnitPrice(item.getUnitPrice());
            dto.setQuantity(item.getQuantity());
            dto.setTaxRate(item.getTaxRate());
            dto.setTotalAmount(item.getTotalLineAmount());
            dto.setPrescriptionId(item.getPrescriptionId());
            itemDTOs.add(dto);
        }

        List<Payment> payments = paymentRepository.findByOrderId(order.getOrderId());
        String paymentStatus = payments.isEmpty() ? "PENDING" : payments.get(0).getStatus().name();

        OrderDTO dto = new OrderDTO();
        dto.setOrderId(order.getOrderId());
        dto.setOrderNumber(order.getOrderNumber());
        dto.setUserId(order.getUserId());
        dto.setStatus(order.getStatus().name());
        dto.setSubtotalAmount(order.getSubtotalAmount());
        dto.setDiscountAmount(order.getDiscountAmount());
        dto.setTaxAmount(order.getTaxAmount());
        dto.setShippingAmount(order.getShippingAmount());
        dto.setTotalAmount(order.getTotalAmount());
        dto.setCurrency(order.getCurrency());
        dto.setItems(itemDTOs);
        dto.setItemCount(itemDTOs.size());
        dto.setCreatedAt(order.getCreatedAt());
        dto.setUpdatedAt(order.getUpdatedAt());
        dto.setPaymentStatus(paymentStatus);
        return dto;
    }
}
