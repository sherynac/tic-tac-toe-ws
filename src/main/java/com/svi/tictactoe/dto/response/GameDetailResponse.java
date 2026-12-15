package com.svi.tictactoe.dto.response;

import java.time.LocalDateTime;

//TODO: list of moves in a game
public class GameDetailResponse {
    private String gameId;
    private String playerId;
    private char symbol;
    private int location;
    private LocalDateTime dateSave;
}
