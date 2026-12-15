package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.response.GameResponse;

import java.util.List;

public interface PlayerService {
    List<GameResponse> getPlayerGames(String playerId);
}
