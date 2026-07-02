package com.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggingExample {

    // Create a logger for this class
    private static final Logger logger = LoggerFactory.getLogger(LoggingExample.class);

    public static void main(String[] args) {

        // Error level - for serious problems that need immediate attention
        logger.error("This is an error message");

        // Warn level - for potentially harmful situations
        logger.warn("This is a warning message");

        // Info level - for general informational messages
        logger.info("This is an info message");

        // Debug level - for detailed debugging information
        logger.debug("This is a debug message");

        System.out.println("Logging demonstration complete.");
    }
}