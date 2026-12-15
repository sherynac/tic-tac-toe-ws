package com.svi.tictactoe.models;

import java.time.LocalDateTime;
import java.util.Date;

public class Move {
    private String gameId;
    private String playerId;
    private char symbol;
    private int location;
    private LocalDateTime dateSave;

    public Move(String gameId, String playerId, char symbol, int location, LocalDateTime dateSave) {
        this.gameId = gameId;
        this.playerId = playerId;
        this.symbol = symbol;
        this.location = location;
        this.dateSave = dateSave;
    }

    public String getGameId() {
        return gameId;
    }

    public void setGameId(String gameId) {
        this.gameId = gameId;
    }

    public String getPlayerId() {
        return playerId;
    }

    public void setPlayerId(String playerId) {
        this.playerId = playerId;
    }

    public char getSymbol() {
        return symbol;
    }

    public void setSymbol(char symbol) {
        this.symbol = symbol;
    }

    public int getLocation() {
        return location;
    }

    public void setLocation(int location) {
        this.location = location;
    }

    public LocalDateTime getDateSave() {
        return dateSave;
    }

    public void setDateSave(LocalDateTime dateSave) {
        this.dateSave = dateSave;
    }
}
