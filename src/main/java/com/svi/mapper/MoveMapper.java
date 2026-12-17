package com.svi.mapper;

import com.svi.dto.request.SaveMoveRequest;
import com.svi.dto.response.MoveResponse;
import com.svi.models.Move;

import javax.enterprise.context.ApplicationScoped;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class MoveMapper {

    public Move toModel(SaveMoveRequest request) {
        return new Move(
                request.getGameId(),
                request.getPlayerId(),
                request.getPlayerName(),
                request.getSymbol(),
                request.getLocation(),
                request.getDateSave()
        );
    }

    public MoveResponse toResponse(Move move) {
        return new MoveResponse(
                move.getGameId(),
                move.getPlayerId(),
                move.getPlayerName(),
                move.getSymbol(),
                move.getLocation(),
                move.getDateSave()
        );
    }

    public List<MoveResponse> toResponseList(List<Move> moves) {
        List<MoveResponse> responses = new ArrayList<>();

        for (Move move : moves) {
            responses.add(toResponse(move));
        }

        return responses;
    }
}
