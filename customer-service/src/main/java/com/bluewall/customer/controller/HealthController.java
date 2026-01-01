package com.bluewall.customer.controller;

import java.util.HashMap;
import java.util.Map;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/health")
@Produces(MediaType.APPLICATION_JSON)
public class HealthController {

    @GET
    public Response health() {
        Map<String, Object> response = new HashMap<>();
        response.put("status", "healthy");
        response.put("service", "customer-service");
        response.put("port", 8081); // or fetch dynamically via @ConfigProperty
        response.put("timestamp", System.currentTimeMillis());

        return Response.ok(response).build();
    }
}
