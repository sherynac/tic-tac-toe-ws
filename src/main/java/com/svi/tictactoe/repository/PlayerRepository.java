package com.svi.tictactoe.repository;

import com.svi.tictactoe.models.Game;

import java.util.List;

public interface PlayerRepository {
    boolean playerExists(String playerId);
    List<String> getPlayerGames(String playerId);
}
