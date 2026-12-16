package com.svi.tictactoe.controller;

import com.svi.tictactoe.constant.SuccessMessages;
import com.svi.tictactoe.dto.response.ApiResponse;

import javax.enterprise.context.RequestScoped;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/health")
@RequestScoped
public class HealthController {

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response health() {
        ApiResponse<Void> response = new ApiResponse<>(null, SuccessMessages.HEALTHY);

        return Response
                .status(Response.Status.OK)
                .entity(response)
                .build();
    }
}
