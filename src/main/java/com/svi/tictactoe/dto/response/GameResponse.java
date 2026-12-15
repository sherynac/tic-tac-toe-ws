package com.svi.tictactoe.dto.response;

import javax.validation.constraints.NotBlank;

public class GameResponse {
    @NotBlank
    private String gameId;

    public GameResponse() {}

    public GameResponse(String gameId) {
        this.gameId = gameId;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }
}
