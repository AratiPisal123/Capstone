package com.bluewall.customer.controller;

import java.util.HashMap;
import java.util.Map;

import com.bluewall.customer.dto.ApiResponse;
import com.bluewall.customer.dto.SendOtpRequest;
import com.bluewall.customer.dto.VerifyOtpRequest;
import com.bluewall.customer.service.OtpService;

import io.quarkus.mailer.Mail;
import io.quarkus.mailer.Mailer;
import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/api/v1/otp")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class OtpController {

    @Inject
    OtpService otpService;

    @Inject
    Mailer mailer;

    @POST
    @Path("/send")
    public Response sendOtp(@Valid SendOtpRequest request) {
        String otp = otpService.generateOtp(request.getIdentifier());

        // Send OTP via email
        try {
            mailer.send(
                    Mail.withText(
                            request.getIdentifier(), // recipient email
                            "Your OTP Code",
                            "Your OTP code is: " + otp + "\nThis code is valid for 5 minutes."
                    )
            );
        } catch (Exception e) {
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity(ApiResponse.error("Failed to send OTP email: " + e.getMessage()))
                    .build();
        }

        Map<String, String> response = new HashMap<>();
        response.put("message", "OTP sent successfully via email");
        // response.put("otp", otp); // optional: remove in production

        return Response.ok(ApiResponse.success(response)).build();
    }

    @POST
    @Path("/verify")
    public Response verifyOtp(@Valid VerifyOtpRequest request) {
        boolean isValid = otpService.verifyOtp(request.getIdentifier(), request.getOtp());

        if (isValid) {
            return Response.ok(ApiResponse.success("OTP verified successfully", null)).build();
        } else {
            return Response.status(Response.Status.BAD_REQUEST)
                    .entity(ApiResponse.error("Invalid OTP"))
                    .build();
        }
    }
}
