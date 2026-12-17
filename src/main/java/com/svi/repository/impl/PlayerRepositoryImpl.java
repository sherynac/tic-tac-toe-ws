package com.svi.repository.impl;

import com.svi.config.RecordsConfig;
import com.svi.constant.GameFileFormat;
import com.svi.models.Player;
import com.svi.repository.PlayerRepository;
import com.svi.util.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.NotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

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

    private void createPlayerFile(String playerId) {
        try {
            Files.createDirectories(recordsConfig.getRecordsDirectory());
            Files.write(playerFile(playerId), new byte[0],
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new IllegalStateException("Unable to create player file: " + playerFile(playerId), e);
        }
    }

    @Override
    public void savePlayerGame(String playerId, String gameId) {
        createPlayerFile(playerId);
        Path file = playerFile(playerId);
        try {
            if (!Files.readAllLines(file).contains(gameId)) {
                Files.write(file,
                        Collections.singletonList(gameId),
                        StandardOpenOption.APPEND);
            }
        } catch (IOException e) {
            throw new IllegalStateException(
                    "Unable to save game " + gameId + " for player " + playerId, e);
        }
    }

    @Override
    public List<Player> getAllPlayers() {
        List<Path> files = RecordFiles.list(recordsConfig.getRecordsDirectory());
        Set<String> playerIds = new TreeSet<>();
        List<Path> gameFiles = new ArrayList<>();

        for (Path file : files) {
            String firstLine = RecordFiles.firstNonEmptyLine(file);
            if (firstLine == null) {
                continue;
            }

            if (firstLine.contains(GameFileFormat.FILE_DELIMITER)) {
                gameFiles.add(file);
            } else {
                playerIds.add(RecordFiles.id(file));
            }
        }

        Map<String, String> playerNames = new HashMap<>();
        for (Path gameFile : gameFiles) {
            collectPlayerNames(gameFile, playerIds, playerNames);
        }

        List<Player> players = new ArrayList<>();
        for (String playerId : playerIds) {
            Player player = new Player();
            player.setPlayerId(playerId);
            player.setPlayerName(playerNames.get(playerId));
            players.add(player);
        }

        return players;
    }

    private void collectPlayerNames(Path gameFile, Set<String> playerIds,
                                    Map<String, String> playerNames) {
        try {
            for (String line : Files.readAllLines(gameFile)) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(GameFileFormat.FILE_DELIMITER, GameFileFormat.SIZE);
                if (parts.length < 2 || !playerIds.contains(parts[GameFileFormat.PLAYER_ID_INDEX])) {
                    continue;
                }

                if (parts.length >= GameFileFormat.SIZE && !parts[GameFileFormat.PLAYER_NAME_INDEX].trim().isEmpty()) {
                    playerNames.put(parts[GameFileFormat.PLAYER_ID_INDEX], parts[GameFileFormat.PLAYER_NAME_INDEX].trim());
                }
            }
        } catch (NoSuchFileException e) {
            // The game file disappeared while scanning; skip it.
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read player names from: " + gameFile, e);
        }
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
        } catch (NoSuchFileException e) {
            throw new NotFoundException();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read games for player: " + playerId, e);
        }
        return games;
    }
}
