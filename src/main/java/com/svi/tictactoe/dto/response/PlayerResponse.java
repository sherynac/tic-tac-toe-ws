package com.svi.tictactoe.dto.response;

import javax.json.bind.annotation.JsonbProperty;

public class PlayerResponse {
    private String playerId;

    public PlayerResponse() {
    }

    public PlayerResponse(String playerId) {
        this.playerId = playerId;
    }

    @JsonbProperty("playerid")
    public String getPlayerId() {
        return playerId;
    }

    @JsonbProperty("playerid")
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }
}
