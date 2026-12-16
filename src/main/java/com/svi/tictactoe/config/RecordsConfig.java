package com.svi.tictactoe.config;

import javax.enterprise.context.ApplicationScoped;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Logger;

/**
 * Shared configuration for the folder that stores game and player records.
 * The folder is read from the {@code game.history.path} context parameter in
 * WEB-INF/web.xml and injected into the repositories.
 */
@ApplicationScoped
public class RecordsConfig {

    private static final Logger LOG = Logger.getLogger(RecordsConfig.class.getName());
    private static final Path DEFAULT_RECORDS_DIRECTORY = Paths.get("records");

    private static volatile Path recordsDirectory = DEFAULT_RECORDS_DIRECTORY;

    public Path getRecordsDirectory() {
        return recordsDirectory;
    }

    static void setRecordsDirectory(Path directory) {
        recordsDirectory = directory.toAbsolutePath().normalize();
        LOG.info("Records directory: " + recordsDirectory);
    }
}
