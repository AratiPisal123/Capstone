package com.bluewall.customer.controller;

import com.bluewall.customer.dto.ApiResponse;
import com.bluewall.customer.dto.WishlistDTO;
import com.bluewall.customer.service.WishlistService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/api/v1/wishlists")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class WishlistController {

    @Inject
    WishlistService wishlistService;

    @Inject
    JsonWebToken jwt;

    /**
     * Get all wishlists of the current user.
     */
    @GET
    public Response getWishlists(@Context SecurityContext ctx) {
        String userId = getUserId();
        List<WishlistDTO> wishlists = wishlistService.getUserWishlists(userId);
        return Response.ok(ApiResponse.success(wishlists)).build();
    }

    /**
     * Add a product to a specific wishlist.
     */
    @POST
    @Path("/{wishlistId}/items/{productId}")
    public Response addToWishlist(@PathParam("wishlistId") String wishlistId,
            @PathParam("productId") String productId,
            @Context SecurityContext ctx) {
        String userId = getUserId();
        wishlistService.addProductToWishlist(userId, wishlistId, productId);
        return Response.ok(ApiResponse.success("Product added to wishlist", null)).build();
    }

    /**
     * Remove a product from a specific wishlist.
     */
    @DELETE
    @Path("/{wishlistId}/items/{productId}")
    public Response removeFromWishlist(@PathParam("wishlistId") String wishlistId,
            @PathParam("productId") String productId,
            @Context SecurityContext ctx) {
        String userId = getUserId();
        wishlistService.removeProductFromWishlist(userId, wishlistId, productId);
        return Response.ok(ApiResponse.success("Product removed from wishlist", null)).build();
    }

    /**
     * Helper method to safely extract the userId from JWT claims.
     */
    private String getUserId() {
        Object claim = jwt.getClaim("userId");
        if (claim == null) {
            throw new WebApplicationException("Missing userId claim in JWT", Response.Status.UNAUTHORIZED);
        }
        return claim.toString();
    }
}
