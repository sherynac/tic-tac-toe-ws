package com.svi.tictactoe.controller;

import com.svi.tictactoe.constant.SuccessMessages;
import com.svi.tictactoe.dto.response.ApiResponse;
import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.dto.response.PlayerResponse;
import com.svi.tictactoe.service.PlayerService;
import com.svi.tictactoe.util.UuidValidator;

import javax.enterprise.context.RequestScoped;
import javax.inject.Inject;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import java.util.List;

@Path("/v1/players")
@RequestScoped
public class PlayerController {
    private PlayerService playerService;

    public PlayerController() {
    }

    @Inject
    public PlayerController(PlayerService playerService) {
        this.playerService = playerService;
    }

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response getAllPlayers() {
        List<PlayerResponse> players = playerService.getAllPlayers();

        ApiResponse<PlayerResponse> response = new ApiResponse<>(players, SuccessMessages.FOUND_RECORD);

        return Response
                .status(Response.Status.OK)
                .entity(response)
                .build();
    }

    @GET
    @Path("{playerId}/games")
    @Produces(MediaType.APPLICATION_JSON)
    public Response getPlayerGames(@PathParam("playerId") String playerId) {
        UuidValidator.requireValid(playerId, "playerId");

        List<GameResponse> gameIds = playerService.getPlayerGames(playerId);
        ApiResponse<GameResponse> response = new ApiResponse<>(gameIds, SuccessMessages.FOUND_RECORD);

        return Response
                .status(Response.Status.OK)
                .entity(response)
                .build();
    }
}
