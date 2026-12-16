package com.svi.tictactoe.controller;

import com.svi.tictactoe.constant.SuccessMessages;
import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.dto.response.MoveResponse;
import com.svi.tictactoe.service.GameService;
import com.svi.tictactoe.util.UuidValidator;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import javax.ws.rs.Consumes;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/v1/games")
@RequestScoped
public class GameController {
    private GameService gameService;

    public GameController() {
    }

    @Inject
    public GameController(GameService gameService) {
        this.gameService = gameService;
    }

    @POST
    @Path("save")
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

    @GET
    @Path("{gameId}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getGameDetails(@PathParam("gameId") String gameId) {
        UuidValidator.requireValid(gameId, "gameId");

        List<MoveResponse> moves = gameService.getMoves(gameId);

        ApiResponse<MoveResponse> response = new ApiResponse<>(moves, SuccessMessages.FOUND_RECORD);

        return Response
                .status(Response.Status.OK)
                .entity(response)
                .build();
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllGames() {
        List<GameResponse> games = gameService.getAllGames();

        ApiResponse<GameResponse> response = new ApiResponse<>(games, SuccessMessages.FOUND_RECORD);

        return Response
                .status(Response.Status.OK)
                .entity(response)
                .build();
    }

}
