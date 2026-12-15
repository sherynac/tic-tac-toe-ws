package com.svi.tictactoe.mapper;

import com.svi.tictactoe.dto.common.ApiResponse;

import com.svi.tictactoe.exceptions.NotFound;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;

public class NotFoundExceptionMapper implements ExceptionMapper<NotFound> {

    @Override
    public Response toResponse(NotFound exception) {

        ApiResponse<Void> response = new ApiResponse<>(null, exception.getMessage());
        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.APPLICATION_JSON)
                .entity(response)
                .build();
    }
}
