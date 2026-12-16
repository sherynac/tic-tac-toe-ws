package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.dto.response.MoveResponse;

import java.util.List;

public interface GameService {
    void saveMove(SaveMoveRequest request);
    List<GameResponse> getAllGames();
    List<MoveResponse> getMoves(String gameId);
}
