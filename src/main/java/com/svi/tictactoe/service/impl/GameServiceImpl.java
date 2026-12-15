package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.models.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.service.GameService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;

@ApplicationScoped
public class GameServiceImpl implements GameService {
    GameRepository gameRepository;

    @Inject GameServiceImpl(GameRepository gameRepository) {
        this.gameRepository = gameRepository;
    }

    @Override
    public void saveMove(SaveMoveRequest request) {

        Move move = new Move(
                request.getGameId(),
                request.getPlayerId(),
                request.getSymbol(),
                request.getLocation(),
                request.getDateSave()
        );

        if (!gameRepository.playerFileExists(request.getPlayerId())) {
            gameRepository.createPlayerFile(request.getPlayerId());
        }

        gameRepository.savePlayerGame(request.getPlayerId(), request.getGameId());

        if (gameRepository.gameFileExists(request.getGameId())) {
            gameRepository.createGameFile(request.getGameId());
        }

        gameRepository.saveMove(move);
    }
}
