package com.svi.tictactoe.controller;

import com.svi.tictactoe.constant.SuccessMessages;
import com.svi.tictactoe.dto.common.ApiResponse;
import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.service.GameService;
import com.svi.tictactoe.service.impl.GameServiceImpl;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/v1/games")
@RequestScoped
public class GameController {
    GameService gameService;

    public GameController() {
    }

    @Inject
    public GameController(GameService gameService){
        this.gameService = gameService;
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response saveMove(@Valid @NotNull SaveMoveRequest request) {

        gameService.saveMove(request);
        ApiResponse<Void> response = new ApiResponse<>(null, SuccessMessages.SAVED_RECORD);

       return Response
               .status(Response.Status.OK)
               .entity(response)
               .build();
    }


}
