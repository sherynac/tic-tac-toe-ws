package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.config.RecordsConfig;
import com.svi.tictactoe.repository.PlayerRepository;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class PlayerRepositoryImpl implements PlayerRepository {

    private final RecordsConfig recordsConfig;

    protected PlayerRepositoryImpl() {
        this(null);
    }

    @Inject
    public PlayerRepositoryImpl(RecordsConfig recordsConfig) {
        this.recordsConfig = recordsConfig;
    }

    private Path playerFile(String playerId) {
        return recordsConfig.getRecordsDirectory().resolve(playerId + ".txt");
    }

    @Override
    public boolean playerExists(String playerId) {
        return Files.exists(playerFile(playerId));
    }

    @Override
    public List<String> getAllPlayerIds() {
        List<String> playerIds = new ArrayList<>();

        for (Path file : RecordFiles.list(recordsConfig.getRecordsDirectory())) {
            String firstLine = RecordFiles.firstNonEmptyLine(file);
            if (firstLine != null && !firstLine.contains(",")) {
                playerIds.add(RecordFiles.id(file));
            }
        }

        Collections.sort(playerIds);
        return playerIds;
    }

    @Override
    public List<String> getPlayerGames(String playerId) {
        List<String> games = new ArrayList<>();
        Path file = playerFile(playerId);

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
