package com.svi.tictactoe.repository;

import com.svi.tictactoe.models.Player;

import java.util.List;

public interface PlayerRepository {
    boolean playerExists(String playerId);
    List<Player> getAllPlayers();
    List<String> getPlayerGames(String playerId);
}
