package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.models.Game;
import com.svi.tictactoe.repository.PlayerRepository;

import javax.enterprise.context.ApplicationScoped;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

@ApplicationScoped
public class PlayerRepositoryImpl implements PlayerRepository {

    private static final Path RECORDS = Paths.get("records");

    @Override
    public boolean playerExists(String playerId) {
        System.out.println("player folder: " + RECORDS.toAbsolutePath());
        return Files.exists(RECORDS.resolve(playerId + ".txt"));
    }

    @Override
    public List<String> getPlayerGames(String playerId) {
        List<String> games = new ArrayList<>();
        Path file = RECORDS.resolve(playerId + ".txt");

        if (!Files.exists(file)) {
            return games;
        }

        try {
            for (String line : Files.readAllLines(file)) {
                if (!line.trim().isEmpty()) {
                    games.add(line);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return games;
    }
}