package com.svi.tictactoe.dto.response;

import javax.json.bind.annotation.JsonbProperty;

public class PlayerResponse {
    private String playerId;
    private String playerName;

    public PlayerResponse() {
    }

    public PlayerResponse(String playerId) {
        this(playerId, null);
    }

    public PlayerResponse(String playerId, String playerName) {
        this.playerId = playerId;
        this.playerName = playerName;
    }

    @JsonbProperty("playerid")
    public String getPlayerId() {
        return playerId;
    }

    @JsonbProperty("playerid")
    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    @JsonbProperty("playerName")
    public String getPlayerName() {
        return playerName;
    }

    @JsonbProperty("playerName")
    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }
}
