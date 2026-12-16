package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.dto.request.SaveMoveRequest;
import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.dto.response.MoveResponse;
import com.svi.tictactoe.models.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.service.GameService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.NotFoundException;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class GameServiceImpl implements GameService {
    private final GameRepository gameRepository;

    protected GameServiceImpl() {
        this(null);
    }

    @Inject
    public GameServiceImpl(GameRepository gameRepository) {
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

        // The repository creates the player and game files when needed.
        gameRepository.savePlayerGame(request.getPlayerId(), request.getGameId());
        gameRepository.saveMove(move);
    }

    @Override
    public List<GameResponse> getAllGames() {
        List<GameResponse> games = new ArrayList<>();

        for (String gameId : gameRepository.getAllGameIds()) {
            games.add(new GameResponse(gameId));
        }

        return games;
    }

    @Override
    public List<MoveResponse> getMoves(String gameId) {
        if (!gameRepository.gameFileExists(gameId)) {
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
