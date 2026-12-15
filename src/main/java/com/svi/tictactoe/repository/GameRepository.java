package com.svi.tictactoe.repository;

import com.svi.tictactoe.dto.response.MoveResponse;
import com.svi.tictactoe.models.Move;

import java.util.List;

public interface GameRepository {
    boolean gameFileExists(String gameId);
    void createGameFile(String gameId);
    void saveMove(Move move);

    boolean playerFileExists(String playerId);
    void createPlayerFile(String playerId);
    void savePlayerGame(String playerId, String gameId);

    List<Move> getMoves(String gameId);
}
