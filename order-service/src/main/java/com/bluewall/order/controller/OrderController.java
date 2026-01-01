// File: src/main/java/com/bluewall/order/controller/OrderController.java
package com.bluewall.order.controller;

import com.bluewall.order.dto.ApiResponse;
import com.bluewall.order.dto.CreateOrderRequest;
import com.bluewall.order.dto.OrderDTO;
import com.bluewall.order.service.OrderService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/api/v1/orders")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class OrderController {

    @Inject
    private OrderService orderService;

    @Inject
    private JsonWebToken jwt;

    @GET
    public Response getOrders(@Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        List<OrderDTO> orders = orderService.getUserOrders(userId);
        return Response.ok(ApiResponse.success(orders)).build();
    }

    @GET
    @Path("/{orderId}")
    public Response getOrder(@PathParam("orderId") String orderId,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        OrderDTO order = orderService.getOrderById(userId, orderId);
        return Response.ok(ApiResponse.success(order)).build();
    }

    @POST
    public Response createOrder(@Valid CreateOrderRequest request,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        OrderDTO order = orderService.createOrder(userId, request);
        return Response.ok(ApiResponse.success("Order created successfully", order)).build();
    }

    @PUT
    @Path("/{orderId}/cancel")
    public Response cancelOrder(@PathParam("orderId") String orderId,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        orderService.cancelOrder(userId, orderId);
        return Response.ok(ApiResponse.success("Order cancelled successfully", null)).build();
    }
}
