package com.bluewall.order.controller;

import com.bluewall.order.dto.ApiResponse;
import com.bluewall.order.dto.TrackingInfoDTO;
import com.bluewall.order.service.TrackingService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/tracking")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class TrackingController {

    @Inject
    TrackingService trackingService;

    @GET
    @Path("/order/{orderId}")
    public Response trackOrder(@PathParam("orderId") String orderId) {
        TrackingInfoDTO tracking = trackingService.getTrackingInfo(orderId);
        return Response.ok(ApiResponse.success(tracking)).build();
    }
}
