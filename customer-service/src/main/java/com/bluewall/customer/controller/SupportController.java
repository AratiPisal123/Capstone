package com.bluewall.customer.controller;

import com.bluewall.customer.dto.ApiResponse;
import com.bluewall.customer.dto.SupportTicketDTO;
import com.bluewall.customer.service.SupportService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.WebApplicationException;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.util.List;

@Path("/api/v1/support")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("USER")
public class SupportController {

    private final SupportService supportService;
    private final JsonWebToken jwt;

    @Inject
    public SupportController(SupportService supportService, JsonWebToken jwt) {
        this.supportService = supportService;
        this.jwt = jwt;
    }

    private String getUserId() {
        Object claim = jwt.getClaim("userId");
        if (claim == null) {
            throw new WebApplicationException("Missing userId claim in JWT", Response.Status.UNAUTHORIZED);
        }
        return claim.toString();
    }

    @GET
    @Path("/tickets")
    public Response getTickets() {
        String userId = getUserId();
        List<SupportTicketDTO> tickets = supportService.getUserTickets(userId);
        return Response.ok(ApiResponse.success(tickets)).build();
    }

    @POST
    @Path("/tickets")
    public Response createTicket(@Valid SupportTicketDTO request) {
        String userId = getUserId();
        SupportTicketDTO ticket = supportService.createTicket(userId, request);
        return Response.ok(ApiResponse.success("Ticket created successfully", ticket)).build();
    }

    @GET
    @Path("/tickets/{ticketId}")
    public Response getTicket(@PathParam("ticketId") String ticketId) {
        String userId = getUserId();
        SupportTicketDTO ticket = supportService.getTicket(userId, ticketId);
        return Response.ok(ApiResponse.success(ticket)).build();
    }
}
