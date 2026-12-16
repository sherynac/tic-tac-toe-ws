package com.svi.tictactoe.mapper;

import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.dto.response.ApiResponse;

import javax.ws.rs.NotFoundException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class NotFoundExceptionMapper implements ExceptionMapper<javax.ws.rs.NotFoundException> {

    @Override
    public Response toResponse(NotFoundException exception) {

        ApiResponse<Void> response = new ApiResponse<>(null, ErrorMessages.NOT_FOUND);
        return Response.status(Response.Status.NOT_FOUND)
                .type(MediaType.APPLICATION_JSON)
                .entity(response)
                .build();
    }
}
