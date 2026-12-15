package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.MoveResponse;
import com.svi.tictactoe.exceptions.NotFoundException;
import com.svi.tictactoe.models.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.service.GameService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.util.ArrayList;
import java.util.List;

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

    @Override
    public List<MoveResponse> getMoves(String gameId) {

        if (!gameRepository.gameFileExists(gameId)) {
            System.out.println("game does not exist");
            throw new NotFoundException();
        }

        List<Move> moveList = gameRepository.getMoves(gameId);
        List<MoveResponse> moves = new ArrayList<>();

        for (Move move : moveList) {
            moves.add(new MoveResponse(
                    move.getGameId(),
                    move.getPlayerId(),
                    move.getSymbol(),
                    move.getLocation(),
                    move.getDateSave()
            ));
        }

        return moves;
    }
}
