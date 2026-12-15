package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.models.Move;
import com.svi.tictactoe.repository.GameRepository;

import javax.enterprise.context.ApplicationScoped;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.util.Collections;

@ApplicationScoped
public class GameRepositoryImpl implements GameRepository {

    private static final Path RECORDS = Paths.get("records");

    @Override
    public boolean gameFileExists(String gameId) {
        System.out.println("game folder: " + RECORDS.toAbsolutePath());

        return Files.exists(RECORDS.resolve(gameId + ".txt"));
    }

    @Override
    public void createGameFile(String gameId) {
        if (gameFileExists(gameId)) {
            return;
        }
        try {
            Files.createDirectories(RECORDS);
            Files.createFile(RECORDS.resolve(gameId + ".txt"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void saveMove(Move move) {
        createGameFile(move.getGameId());

        String line = String.join(",",
                move.getGameId(),
                move.getPlayerId(),
                String.valueOf(move.getSymbol()),
                String.valueOf(move.getLocation()),
                LocalDateTime.now().toString());
        try {
            Files.write(RECORDS.resolve(move.getGameId() + ".txt"),
                    Collections.singletonList(line),
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public boolean playerFileExists(String playerId) {
        return Files.exists(RECORDS.resolve(playerId + ".txt"));
    }

    @Override
    public void createPlayerFile(String playerId) {
        if (playerFileExists(playerId)) {
            return;
        }
        try {
            Files.createDirectories(RECORDS);
            Files.createFile(RECORDS.resolve(playerId + ".txt"));
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void savePlayerGame(String playerId, String gameId) {
        createPlayerFile(playerId);
        Path file = RECORDS.resolve(playerId + ".txt");
        try {
            if (!Files.readAllLines(file).contains(gameId)) {
                Files.write(file,
                        Collections.singletonList(gameId),
                        StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}