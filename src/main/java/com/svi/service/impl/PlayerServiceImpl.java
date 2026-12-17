package com.svi.service.impl;

import com.svi.dto.response.GameResponse;
import com.svi.dto.response.PlayerResponse;
import com.svi.mapper.GameMapper;
import com.svi.mapper.PlayerMapper;
import com.svi.repository.PlayerRepository;
import com.svi.service.PlayerService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.NotFoundException;
import java.util.List;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {
    private final PlayerRepository playerRepository;
    private final PlayerMapper playerMapper;
    private final GameMapper gameMapper;

    protected PlayerServiceImpl() {
        this(null, null, null);
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository,
                             PlayerMapper playerMapper,
                             GameMapper gameMapper) {
        this.playerRepository = playerRepository;
        this.playerMapper = playerMapper;
        this.gameMapper = gameMapper;
    }

    @Override
    public List<PlayerResponse> getAllPlayers() {
        return playerMapper.toResponseList(playerRepository.getAllPlayers());
    }

    @Override
    public List<GameResponse> getPlayerGames(String playerId) {
        if (!playerRepository.playerExists(playerId)) {
            throw new NotFoundException();
        }

        return gameMapper.toResponseList(playerRepository.getPlayerGames(playerId));
    }
}
