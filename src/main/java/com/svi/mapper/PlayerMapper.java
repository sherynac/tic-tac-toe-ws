package com.svi.mapper;

import com.svi.dto.response.PlayerResponse;
import com.svi.models.Player;

import javax.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PlayerMapper {

    public PlayerResponse toResponse(Player player) {
        return new PlayerResponse(player.getPlayerId(), player.getPlayerName());
    }

    public List<PlayerResponse> toResponseList(List<Player> players) {
        List<PlayerResponse> responses = new ArrayList<>();

        for (Player player : players) {
            responses.add(toResponse(player));
        }

        return responses;
    }
}
