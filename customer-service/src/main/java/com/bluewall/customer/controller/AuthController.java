package com.bluewall.customer.controller;

import java.util.Objects;

import com.bluewall.customer.dto.ApiResponse;
import com.bluewall.customer.dto.AuthResponse;
import com.bluewall.customer.dto.LoginRequest;
import com.bluewall.customer.dto.RegisterRequest;
import com.bluewall.customer.service.AuthService;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.BadRequestException;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.HeaderParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {

    private final AuthService authService;

    @Inject
    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @POST
    @Path("/register")
    public Response register(@Valid RegisterRequest request) {
        AuthResponse response = authService.register(request);
        return Response.status(Response.Status.CREATED)
                .entity(ApiResponse.success("Registration successful", response))
                .build();
    }

    @POST
    @Path("/login")
    public Response login(@Valid LoginRequest request) {
        AuthResponse response = authService.login(request);
        return Response.ok(ApiResponse.success("Login successful", response)).build();
    }

    @POST
    @Path("/logout")
    public Response logout(@HeaderParam("userId") String userId,
            @HeaderParam("sessionId") String sessionId) {

        if (Objects.isNull(userId) || Objects.isNull(sessionId)) {
            throw new BadRequestException("userId and sessionId headers are required");
        }

        authService.logout(userId, sessionId);
        return Response.ok(ApiResponse.success("Logout successful", null)).build();
    }
}
