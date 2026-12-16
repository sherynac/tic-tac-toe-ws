package com.svi.tictactoe.mapper;

import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.dto.response.ApiResponse;

import javax.ws.rs.BadRequestException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class BadRequestExceptionMapper implements ExceptionMapper<BadRequestException> {
    @Override
    public Response toResponse(BadRequestException exception) {
        ApiResponse<Void> response = new ApiResponse<>(null, ErrorMessages.INVALID_REQUEST);
        return Response.status(Response.Status.BAD_REQUEST)
                .type(MediaType.APPLICATION_JSON)
                .entity(response)
                .build();
    }
}
