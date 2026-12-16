package com.svi.tictactoe.mapper;

import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.ExceptionMapper;
import javax.ws.rs.ext.Provider;

import com.svi.tictactoe.constant.ErrorMessages;
import com.svi.tictactoe.dto.response.ApiResponse;

import java.util.logging.Level;
import java.util.logging.Logger;

@Provider
public class GeneralExceptionMapper implements ExceptionMapper<Exception> {

    private static final Logger LOG =
            Logger.getLogger(GeneralExceptionMapper.class.getName());

    @Override
    public Response toResponse(Exception exception) {
        ApiResponse<Void> response = new ApiResponse<>(null, ErrorMessages.UNEXPECTED_EXCEPTION);

        LOG.log(Level.SEVERE, "Unhandled " + exception.getClass().getName(), exception);

        for (Throwable t = exception.getCause(); t != null; t = t.getCause()) {
            LOG.severe("  caused by " + t.getClass().getName() + ": " + t.getMessage());
        }

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .type(MediaType.APPLICATION_JSON)
                .entity(response)
                .build();
    }
}
