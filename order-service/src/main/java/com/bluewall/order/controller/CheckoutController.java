// File: src/main/java/com/bluewall/order/controller/CheckoutController.java
package com.bluewall.order.controller;

import com.bluewall.order.dto.*;
import com.bluewall.order.service.CheckoutService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/api/v1/checkout")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class CheckoutController {

    @Inject
    CheckoutService checkoutService;

    @Inject
    JsonWebToken jwt;

    @POST
    public Response checkout(@Valid CheckoutRequest request,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        OrderDTO order = checkoutService.processCheckout(userId, request);
        return Response.ok(ApiResponse.success("Order placed successfully", order)).build();
    }
}
