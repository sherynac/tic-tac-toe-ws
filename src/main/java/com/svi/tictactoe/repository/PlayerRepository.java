package com.svi.tictactoe.repository;

import java.util.List;

public interface PlayerRepository {
    boolean playerExists(String playerId);
    List<String> getAllPlayerIds();
    List<String> getPlayerGames(String playerId);
}
