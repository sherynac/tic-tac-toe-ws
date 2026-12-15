package com.svi.tictactoe.mapper;

import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.dto.common.ApiResponse;

import javax.json.bind.JsonbException;
import javax.ws.rs.ProcessingException;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

@Provider
public class ProcessingExceptionMapper implements ExceptionMapper<ProcessingException> {

    @Override
    public Response toResponse(ProcessingException e) {
        ApiResponse<Void> response = new ApiResponse<>(null, ErrorMessages.INVALID_REQUEST);

        return Response.status(Response.Status.BAD_REQUEST)
                .type(MediaType.APPLICATION_JSON)
                .entity(response)
                .build();
    }
}
