package com.svi.tictactoe.config;

import javax.servlet.ServletContextEvent;
import javax.servlet.ServletContextListener;
import javax.servlet.annotation.WebListener;
import java.nio.file.Paths;

/**
 * Reads the records directory from WEB-INF/web.xml when the web application
 * starts. The value is shared with the repositories through {@link RecordsConfig}.
 */
@WebListener
public class ContextInitializer implements ServletContextListener {

    private static final String RECORDS_DIRECTORY_PARAM = "game.history.path";

    @Override
    public void contextInitialized(ServletContextEvent event) {
        String configuredDirectory = event.getServletContext().getInitParameter(RECORDS_DIRECTORY_PARAM);
        if (configuredDirectory != null && !configuredDirectory.trim().isEmpty()) {
            RecordsConfig.setRecordsDirectory(Paths.get(configuredDirectory.trim()));
        }
    }
}
