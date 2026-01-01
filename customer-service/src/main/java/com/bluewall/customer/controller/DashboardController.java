package com.bluewall.customer.controller;

import com.bluewall.customer.config.SecurityConfig;
import com.bluewall.customer.dto.ApiResponse;
import com.bluewall.customer.dto.DashboardStatsDTO;
import com.bluewall.customer.service.DashboardService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/dashboard")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("USER")
public class DashboardController {

    private final DashboardService dashboardService;
    private final SecurityConfig securityConfig;

    @Inject
    public DashboardController(DashboardService dashboardService, SecurityConfig securityConfig) {
        this.dashboardService = dashboardService;
        this.securityConfig = securityConfig;
    }

    /**
     * Get dashboard statistics for the currently authenticated user.
     */
    @GET
    @Path("/stats")
    public Response getDashboardStats() {
        String userId = securityConfig.getCurrentUserId()
                .orElseThrow(() -> new WebApplicationException("User not authenticated", Response.Status.UNAUTHORIZED));

        DashboardStatsDTO stats = dashboardService.getDashboardStats(userId);
        return Response.ok(ApiResponse.success(stats)).build();
    }
}
