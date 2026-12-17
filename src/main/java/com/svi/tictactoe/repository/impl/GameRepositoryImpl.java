package com.svi.tictactoe.repository.impl;

import com.svi.tictactoe.config.RecordsConfig;
import com.svi.tictactoe.constant.DateFormats;
import com.svi.tictactoe.constant.GameFileFormat;
import com.svi.tictactoe.models.Move;
import com.svi.tictactoe.repository.GameRepository;
import com.svi.tictactoe.util.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@ApplicationScoped
public class GameRepositoryImpl implements GameRepository {

    private final RecordsConfig recordsConfig;

    protected GameRepositoryImpl() {
        this(null);
    }

    @Inject
    public GameRepositoryImpl(RecordsConfig recordsConfig) {
        this.recordsConfig = recordsConfig;
    }

    private Path recordsDirectory() {
        return recordsConfig.getRecordsDirectory();
    }

    private Path gameFile(String gameId) {
        return recordsDirectory().resolve(gameId + ".txt");
    }

    private Path playerFile(String playerId) {
        return recordsDirectory().resolve(playerId + ".txt");
    }

    @Override
    public boolean gameFileExists(String gameId) {
        return Files.exists(gameFile(gameId));
    }

    private void createGameFile(String gameId) {
        try {
            Files.createDirectories(recordsDirectory());
            Files.write(gameFile(gameId), new byte[0],
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public void saveMove(Move move) {
        createGameFile(move.getGameId());

        LocalDateTime dateSave = move.getDateSave();

        String line = String.join(GameFileFormat.FILE_DELIMITER,
                move.getGameId(),
                move.getPlayerId(),
                move.getPlayerName(),
                String.valueOf(move.getSymbol()),
                String.valueOf(move.getLocation()),
                dateSave.format(DateFormats.DATE_SAVE_FORMATTER)
        );

        try {
            Files.write(gameFile(move.getGameId()),
                    Collections.singletonList(line),
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    private void createPlayerFile(String playerId) {
        try {
            Files.createDirectories(recordsDirectory());
            Files.write(playerFile(playerId), new byte[0],
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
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
            throw new UncheckedIOException(e);
        }
    }

    @Override
    public List<String> getAllGameIds() {
        List<String> gameIds = new ArrayList<>();

        for (Path file : RecordFiles.list(recordsDirectory())) {
            String firstLine = RecordFiles.firstNonEmptyLine(file);
            if (firstLine != null && firstLine.split(GameFileFormat.FILE_DELIMITER, -1).length >= 5) {
                gameIds.add(RecordFiles.id(file));
            }
        }

        Collections.sort(gameIds);
        return gameIds;
    }

    @Override
    public List<Move> getMoves(String gameId) {
        List<Move> moves = new ArrayList<>();
        try {
            for (String line : Files.readAllLines(gameFile(gameId))) {
                if (line.trim().isEmpty()) {
                    continue;
                }

                String[] parts = line.split(GameFileFormat.FILE_DELIMITER, GameFileFormat.SIZE);

                moves.add(new Move(
                        parts[GameFileFormat.GAME_ID_INDEX],
                        parts[GameFileFormat.PLAYER_ID_INDEX],
                        parts[GameFileFormat.PLAYER_NAME_INDEX],
                        parts[GameFileFormat.SYMBOL_INDEX].charAt(0),
                        Integer.parseInt(parts[GameFileFormat.LOCATION_INDEX]),
                        parseDateSave(parts[GameFileFormat.DATE_INDEX])));
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
        return moves;
    }

    private LocalDateTime parseDateSave(String value) {
        try {
            return LocalDateTime.parse(value, DateFormats.DATE_SAVE_FORMATTER);
        } catch (DateTimeParseException exception) {
            return LocalDateTime.parse(value);
        }
    }
}
