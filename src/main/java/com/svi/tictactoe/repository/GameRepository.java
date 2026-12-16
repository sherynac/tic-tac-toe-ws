package com.svi.tictactoe.repository;

import com.svi.tictactoe.models.Move;

import java.util.List;

public interface GameRepository {
    boolean gameFileExists(String gameId);
    void saveMove(Move move);

    void savePlayerGame(String playerId, String gameId);

    List<String> getAllGameIds();

    List<Move> getMoves(String gameId);
}
