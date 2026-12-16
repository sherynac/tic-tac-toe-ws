package com.svi.tictactoe.dto.response;

import javax.json.bind.annotation.JsonbProperty;

public class GameResponse {
    private String gameId;

    public GameResponse() {
    }

    public GameResponse(String gameId) {
        this.gameId = gameId;
    }

    @JsonbProperty("gameid")
    public String getGameId() {
        return gameId;
    }

    @JsonbProperty("gameid")
    public void setGameId(String gameId) {
        this.gameId = gameId;
    }
}
