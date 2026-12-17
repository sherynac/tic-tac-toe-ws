package com.svi.dto.request;

import com.svi.constant.DateFormats;
import com.svi.constant.GameFileFormat;
import com.svi.util.UuidValidator;

import javax.json.bind.annotation.JsonbDateFormat;
import javax.json.bind.annotation.JsonbProperty;
import javax.validation.constraints.AssertTrue;
import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import java.time.LocalDateTime;

public class SaveMoveRequest {

    @NotBlank
    @Pattern(regexp = UuidValidator.UUID_PATTERN, message = "gameid must be a valid UUID")
    @JsonbProperty("gameid")
    private String gameId;

    @NotBlank
    @Pattern(regexp = UuidValidator.UUID_PATTERN, message = "playerid must be a valid UUID")
    @JsonbProperty("playerid")
    private String playerId;

    @NotBlank
    @Pattern(regexp = GameFileFormat.PLAYER_NAME_PATTERN, message = "playerName must not contain commas or line breaks")
    @JsonbProperty("playerName")
    private String playerName;

    @NotNull
    private Character symbol;

    @NotNull
    @Min(0)
    @Max(8)
    private Integer location;

    @NotNull
    @JsonbDateFormat(DateFormats.DATE_SAVE_PATTERN)
    @JsonbProperty("datesave")
    private LocalDateTime dateSave;

    public SaveMoveRequest() {
    }

    public SaveMoveRequest(String gameId, String playerId, String playerName,
                           Character symbol, Integer location, LocalDateTime dateSave) {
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

    @AssertTrue(message = "symbol must be X or O")
    public boolean isSymbolValid() {
        return symbol != null && (symbol == 'X' || symbol == 'O');
    }

    @AssertTrue(message = "gameid and playerid must be different")
    public boolean isGameAndPlayerIdDifferent() {
        return gameId == null || playerId == null || !gameId.equalsIgnoreCase(playerId);
    }
}
