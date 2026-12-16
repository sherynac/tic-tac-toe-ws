package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.dto.response.PlayerResponse;

import java.util.List;

public interface PlayerService {
    List<PlayerResponse> getAllPlayers();
    List<GameResponse> getPlayerGames(String playerId);
}
