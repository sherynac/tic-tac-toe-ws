package com.svi.tictactoe.service;

import com.svi.tictactoe.dto.request.SaveMoveRequest;

public interface GameService {
    void saveMove(SaveMoveRequest request);
}
