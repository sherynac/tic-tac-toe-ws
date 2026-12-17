package com.svi.mapper;

import com.svi.dto.response.GameResponse;

import javax.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class GameMapper {

    public GameResponse toResponse(String gameId) {
        return new GameResponse(gameId);
    }

    public List<GameResponse> toResponseList(List<String> gameIds) {
        List<GameResponse> games = new ArrayList<>();

        for (String gameId : gameIds) {
            games.add(toResponse(gameId));
        }

        return games;
    }
}
