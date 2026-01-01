// File: src/main/java/com/bluewall/order/controller/ShipmentController.java
package com.bluewall.order.controller;

import com.bluewall.order.dto.ApiResponse;
import com.bluewall.order.dto.ShipmentDTO;
import com.bluewall.order.service.ShipmentService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.List;

@Path("/api/v1/shipments")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class ShipmentController {

    @Inject
    ShipmentService shipmentService;

    @GET
    @Path("/order/{orderId}")
    public Response getOrderShipments(@PathParam("orderId") String orderId) {
        List<ShipmentDTO> shipments = shipmentService.getOrderShipments(orderId);
        return Response.ok(ApiResponse.success(shipments)).build();
    }

    @GET
    @Path("/track/{trackingNumber}")
    public Response trackShipment(@PathParam("trackingNumber") String trackingNumber) {
        ShipmentDTO shipment = shipmentService.getShipmentByTracking(trackingNumber);
        return Response.ok(ApiResponse.success(shipment)).build();
    }
}
