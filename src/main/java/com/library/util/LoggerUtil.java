package com.library.util;

import java.util.logging.ConsoleHandler;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.logging.SimpleFormatter;

/**
 * Utility class for configuring and obtaining loggers.
 */
public class LoggerUtil {
    private static final Logger rootLogger = Logger.getLogger("com.library");

    static {
        // Configure standard logging format to console
        ConsoleHandler handler = new ConsoleHandler();
        handler.setFormatter(new SimpleFormatter());
        handler.setLevel(Level.ALL);
        
        rootLogger.setUseParentHandlers(false);
        rootLogger.addHandler(handler);
        rootLogger.setLevel(Level.ALL);
    }

    public static Logger getLogger(Class<?> clazz) {
        return Logger.getLogger(clazz.getName());
    }
}
