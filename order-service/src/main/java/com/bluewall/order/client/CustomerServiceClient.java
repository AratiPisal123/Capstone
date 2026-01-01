package com.bluewall.order.client;

import com.bluewall.order.client.dto.AddressDTO;
import com.bluewall.order.client.dto.UserProfileDTO;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.core.MediaType;
import jakarta.inject.Inject;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.eclipse.microprofile.jwt.JsonWebToken;

@Path("/api/v1")
@RegisterRestClient(configKey = "customer-service")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public interface CustomerServiceClient {

    @GET
    @Path("/users/profile")
    UserProfileDTO getUserProfile(@jakarta.ws.rs.HeaderParam("Authorization") String authHeader);

    @GET
    @Path("/addresses/{addressId}")
    AddressDTO getAddress(
            @PathParam("addressId") String addressId,
            @jakarta.ws.rs.HeaderParam("Authorization") String authHeader
    );
}
