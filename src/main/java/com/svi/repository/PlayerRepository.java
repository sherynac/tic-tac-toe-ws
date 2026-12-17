package com.svi.repository;

import com.svi.models.Player;

import java.util.List;

public interface PlayerRepository {
    boolean playerExists(String playerId);
    List<Player> getAllPlayers();
    List<String> getPlayerGames(String playerId);
}
