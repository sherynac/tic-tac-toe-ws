package com.svi.tictactoe.dto.response;

import com.svi.tictactoe.constant.DateFormats;

import javax.json.bind.annotation.JsonbDateFormat;
import javax.json.bind.annotation.JsonbProperty;
import java.time.LocalDateTime;

public class MoveResponse {
    private String gameId;
    private String playerId;
    private String playerName;
    private Character symbol;
    private Integer location;
    private LocalDateTime dateSave;

    public MoveResponse() {
    }

    public MoveResponse(String gameId, String playerId, String playerName, Character symbol,
                        Integer location, LocalDateTime dateSave) {
        this.gameId = gameId;
        this.playerId = playerId;
        this.playerName = playerName;
        this.symbol = symbol;
        this.location = location;
        this.dateSave = dateSave;
    }

    @JsonbProperty("gameid")
    public String getGameId() {
        return gameId;
    }

    @JsonbProperty("gameid")
    public void setGameId(String gameId) {
        this.gameId = gameId;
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

    public Character getSymbol() {
        return symbol;
    }

    public void setSymbol(Character symbol) {
        this.symbol = symbol;
    }

    public Integer getLocation() {
        return location;
    }

    public void setLocation(Integer location) {
        this.location = location;
    }

    @JsonbDateFormat(DateFormats.DATE_SAVE_PATTERN)
    @JsonbProperty("datesave")
    public LocalDateTime getDateSave() {
        return dateSave;
    }

    @JsonbProperty("datesave")
    public void setDateSave(LocalDateTime dateSave) {
        this.dateSave = dateSave;
    }
}
