package com.bluewall.customer.controller;

import java.util.List;

import com.bluewall.customer.config.SecurityConfig;
import com.bluewall.customer.dto.AddressDTO;
import com.bluewall.customer.dto.ApiResponse;
import com.bluewall.customer.service.AddressService;

import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/addresses")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@RolesAllowed("USER")
public class AddressController {

    private final AddressService addressService;
    private final SecurityConfig securityConfig;

    @Inject
    public AddressController(AddressService addressService, SecurityConfig securityConfig) {
        this.addressService = addressService;
        this.securityConfig = securityConfig;
    }

    private String getUserId() {
        return securityConfig.getCurrentUserId()
                .orElseThrow(() -> new WebApplicationException("Unauthorized", Response.Status.UNAUTHORIZED));
    }

    @GET
    public Response getAddresses() {
        List<AddressDTO> addresses = addressService.getUserAddresses(getUserId());
        return Response.ok(ApiResponse.success(addresses)).build();
    }

    @POST
    public Response addAddress(@Valid AddressDTO request) {
        AddressDTO address = addressService.addAddress(getUserId(), request);
        return Response.status(Response.Status.CREATED)
                .entity(ApiResponse.success("Address added successfully", address))
                .build();
    }

    @PUT
    @Path("/{addressId}")
    public Response updateAddress(@PathParam("addressId") String addressId,
            @Valid AddressDTO request) {
        AddressDTO address = addressService.updateAddress(getUserId(), addressId, request);
        return Response.ok(ApiResponse.success("Address updated successfully", address)).build();
    }

    @DELETE
    @Path("/{addressId}")
    public Response deleteAddress(@PathParam("addressId") String addressId) {
        addressService.deleteAddress(getUserId(), addressId);
        return Response.ok(ApiResponse.<Void>success("Address deleted successfully", null)).build();
    }

    @PUT
    @Path("/{addressId}/set-default")
    public Response setDefaultAddress(@PathParam("addressId") String addressId) {
        addressService.setDefaultAddress(getUserId(), addressId);
        return Response.ok(ApiResponse.<Void>success("Default address updated", null)).build();
    }
}
