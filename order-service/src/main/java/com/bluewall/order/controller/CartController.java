package com.bluewall.order.controller;

import com.bluewall.order.dto.AddToCartRequest;
import com.bluewall.order.dto.CartDTO;
import com.bluewall.order.dto.ApiResponse;
import com.bluewall.order.service.CartService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/api/v1/cart")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class CartController {

    @Inject
    CartService cartService;

    @Inject
    JsonWebToken jwt;

    @GET
    public Response getCart(@Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        CartDTO cart = cartService.getCartByUserId(userId);
        return Response.ok(ApiResponse.success(cart)).build();
    }

    @POST
    @Path("/items")
    public Response addToCart(@Valid AddToCartRequest request,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        CartDTO cart = cartService.addToCart(userId, request);
        return Response.ok(ApiResponse.success("Item added to cart", cart)).build();
    }

    @PUT
    @Path("/items/{itemId}")
    public Response updateCartItem(@PathParam("itemId") String itemId,
            @QueryParam("quantity") int quantity,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        CartDTO cart = cartService.updateCartItem(userId, itemId, quantity);
        return Response.ok(ApiResponse.success("Cart item updated", cart)).build();
    }

    @DELETE
    @Path("/items/{itemId}")
    public Response removeFromCart(@PathParam("itemId") String itemId,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        cartService.removeFromCart(userId, itemId);
        return Response.ok(ApiResponse.success("Item removed from cart", null)).build();
    }

    @DELETE
    public Response clearCart(@Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        cartService.clearCart(userId);
        return Response.ok(ApiResponse.success("Cart cleared", null)).build();
    }
}
