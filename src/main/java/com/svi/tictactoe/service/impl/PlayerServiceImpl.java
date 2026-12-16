package com.svi.tictactoe.service.impl;

import com.svi.tictactoe.dto.response.GameResponse;
import com.svi.tictactoe.dto.response.PlayerResponse;
import com.svi.tictactoe.models.Player;
import com.svi.tictactoe.repository.PlayerRepository;
import com.svi.tictactoe.service.PlayerService;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.NotFoundException;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PlayerServiceImpl implements PlayerService {
    private final PlayerRepository playerRepository;

    protected PlayerServiceImpl() {
        this(null);
    }

    @Inject
    public PlayerServiceImpl(PlayerRepository playerRepository) {
        this.playerRepository = playerRepository;
    }

    @Override
    public List<PlayerResponse> getAllPlayers() {
        List<PlayerResponse> players = new ArrayList<>();

        for (Player player : playerRepository.getAllPlayers()) {
            players.add(new PlayerResponse(player.getPlayerId(), player.getPlayerName()));
        }

        return players;
    }

    @Override
    public List<GameResponse> getPlayerGames(String playerId) {
        if (!playerRepository.playerExists(playerId)) {
            throw new NotFoundException();
        }

        List<String> playerGames = playerRepository.getPlayerGames(playerId);
        List<GameResponse> gameIds = new ArrayList<>();

        for (String gameId : playerGames) {
            gameIds.add(new GameResponse(gameId));
        }

        return gameIds;
    }
}
