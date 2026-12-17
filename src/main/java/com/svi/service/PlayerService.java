package com.svi.service;

import com.svi.dto.response.GameResponse;
import com.svi.dto.response.PlayerResponse;

import java.util.List;

public interface PlayerService {
    List<PlayerResponse> getAllPlayers();
    List<GameResponse> getPlayerGames(String playerId);
}
