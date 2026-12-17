package com.svi.service;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.MoveResponse;

import java.util.List;

public interface GameService {
    void saveMove(SaveMoveRequest request);
    List<GameResponse> getAllGames();
    List<MoveResponse> getMoves(String gameId);
}
