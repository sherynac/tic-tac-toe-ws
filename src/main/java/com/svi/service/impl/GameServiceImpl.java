package com.svi.service.impl;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.GameResponse;
import com.svi.dto.response.MoveResponse;
import com.svi.mapper.GameMapper;
import com.svi.mapper.MoveMapper;
import com.svi.models.Move;
import com.svi.repository.GameRepository;
import com.svi.repository.PlayerRepository;
import com.svi.service.GameService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.BadRequestException;
import javax.ws.rs.NotFoundException;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

@ApplicationScoped
public class GameServiceImpl implements GameService {
    private final GameRepository gameRepository;
    private final PlayerRepository playerRepository;
    private final MoveMapper moveMapper;
    private final Object saveLock = new Object();

    protected GameServiceImpl() {
        this(null, null, null);
    }

    @Inject
    public GameServiceImpl(GameRepository gameRepository,
                           PlayerRepository playerRepository,
                           MoveMapper moveMapper) {
        this.gameRepository = gameRepository;
        this.playerRepository = playerRepository;
        this.moveMapper = moveMapper;
    }

    @Override
    public void saveMove(SaveMoveRequest request) {
        synchronized (saveLock) {
            validateLocationIsFree(request.getGameId(), request.getLocation());

            Move move = moveMapper.toModel(request);

            playerRepository.savePlayerGame(request.getPlayerId(), request.getGameId());
            gameRepository.saveMove(move);
        }
    }

    private void validateLocationIsFree(String gameId, Integer location) {
        if (!gameRepository.gameFileExists(gameId)) {
            return;
        }

        for (Move move : gameRepository.getMoves(gameId)) {
            if (Objects.equals(move.getLocation(), location)) {
                throw new BadRequestException("Location " + location + " is already occupied.");
            }
        }
    }

    @Override
    public List<MoveResponse> getMoves(String gameId) {
        if (!gameRepository.gameFileExists(gameId)) {
            throw new NotFoundException();
        }

        List<Move> moveList = gameRepository.getMoves(gameId);
        moveList.sort(Comparator.comparing(
                Move::getDateSave,
                Comparator.nullsLast(Comparator.naturalOrder())));

        return moveMapper.toResponseList(moveList);
    }
}
