package com.svi.tictactoe.config;

import javax.annotation.PostConstruct;
import javax.annotation.Resource;
import javax.enterprise.context.ApplicationScoped;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.logging.Logger;

@ApplicationScoped
public class RecordsConfig {

    private static final Logger LOG = Logger.getLogger(RecordsConfig.class.getName());
    private static final String INSTANCE_ROOT_PROPERTY = "com.sun.aas.instanceRoot";

    @Resource(lookup = "java:comp/env/game.history.path")
    private String configuredDirectory;

    private Path recordsDirectory;

    @PostConstruct
    void init() {
        String directory = configuredDirectory.trim();

        recordsDirectory = Paths.get(System.getProperty(INSTANCE_ROOT_PROPERTY, ""))
                .resolve(directory)
                .toAbsolutePath()
                .normalize();

        LOG.info("Records directory: " + recordsDirectory);
    }

    public Path getRecordsDirectory() {
        return recordsDirectory;
    }
}