package com.svi.tictactoe.config;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.enterprise.context.ApplicationScoped;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Logger;

/**
 * Shared configuration for the folder that stores game and player records.
 * The folder is read from the {@code game.history.path} environment entry in
 * WEB-INF/web.xml and injected into the repositories.
 */
@ApplicationScoped
public class RecordsConfig {

    private static final Logger LOG = Logger.getLogger(RecordsConfig.class.getName());

    @Resource(lookup = "java:comp/env/game.history.path")
    private String configuredDirectory;

    private Path recordsDirectory;

    @PostConstruct
    void init() {
        String directory = configuredDirectory.trim();

        recordsDirectory = Paths.get(directory).toAbsolutePath().normalize();
        LOG.info("Records directory: " + recordsDirectory);
    }

    public Path getRecordsDirectory() {
        return recordsDirectory;
    }
}
