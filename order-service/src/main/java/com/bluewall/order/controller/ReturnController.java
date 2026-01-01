package com.bluewall.order.controller;

import com.bluewall.order.dto.ApiResponse;
import com.bluewall.order.dto.ReturnOrderRequest;
import com.bluewall.order.entity.Return;
import com.bluewall.order.service.ReturnService;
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

@Path("/api/v1/returns")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed({"USER"})
public class ReturnController {

    @Inject
    ReturnService returnService;

    @Inject
    JsonWebToken jwt;

    @POST
    @Path("/order/{orderId}")
    public Response createReturn(@PathParam("orderId") String orderId,
            @Valid ReturnOrderRequest request,
            @Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        Return ret = returnService.createReturn(userId, orderId, request);
        return Response.ok(ApiResponse.success("Return request created", ret)).build();
    }

    @GET
    public Response getReturns(@Context SecurityContext ctx) {
        String userId = jwt.getClaim("userId");
        List<Return> returns = returnService.getUserReturns(userId);
        return Response.ok(ApiResponse.success(returns)).build();
    }
}
