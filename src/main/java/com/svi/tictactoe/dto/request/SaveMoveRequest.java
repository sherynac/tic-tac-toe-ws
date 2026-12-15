package com.svi.tictactoe.dto.request;

import javax.validation.constraints.*;
import java.time.LocalDateTime;

public class SaveMoveRequest {
    @NotBlank
    private String gameId;

    @NotBlank
    private String playerId;

    @NotNull
    private char symbol;

    @NotNull
    @Min(1) @Max(9)
    private int location;

    @NotNull
    private LocalDateTime dateSave;

    public SaveMoveRequest() {

    }

    public SaveMoveRequest(String gameId, String playerId, char symbol, int location, LocalDateTime dateSave) {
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

    @AssertTrue
    private boolean isSymbolValid() {
        return symbol == 'X' || symbol == 'O';
    }
}
