package com.svi.repository.impl;

import com.svi.config.RecordsConfig;
import com.svi.constant.DateFormats;
import com.svi.constant.GameFileFormat;
import com.svi.models.Move;
import com.svi.repository.GameRepository;
import com.svi.util.RecordFiles;

import javax.enterprise.context.ApplicationScoped;
import javax.inject.Inject;
import javax.ws.rs.NotFoundException;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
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
            throw new IllegalStateException("Unable to create game file: " + gameFile(gameId), e);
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
            throw new IllegalStateException("Unable to save move for game: " + move.getGameId(), e);
        }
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
        } catch (NoSuchFileException e) {
            throw new NotFoundException();
        } catch (IOException e) {
            throw new IllegalStateException("Unable to read moves for game: " + gameId, e);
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
