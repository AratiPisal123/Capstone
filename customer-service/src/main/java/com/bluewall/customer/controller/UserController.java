package com.bluewall.customer.controller;

import com.bluewall.customer.dto.*;
import com.bluewall.customer.service.UserService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.SecurityContext;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/api/v1/users")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UserController {
    
    @Inject
    UserService userService;
    
    @Inject
    JsonWebToken jwt;
    
    @GET
    @Path("/profile")
    @RolesAllowed({"USER"})
    public Response getProfile(@Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        UserProfileDTO profile = userService.getProfile(userId);
        return Response.ok(ApiResponse.success(profile)).build();
    }
    
    @PUT
    @Path("/profile")
    @RolesAllowed({"USER"})
    public Response updateProfile(@Valid UpdateProfileRequest request,
                                 @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        UserProfileDTO profile = userService.updateProfile(userId, request);
        return Response.ok(ApiResponse.success("Profile updated successfully", profile)).build();
    }
}
