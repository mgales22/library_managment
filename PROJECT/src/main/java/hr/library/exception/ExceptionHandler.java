package hr.library.exception;

import java.util.logging.Level;
import java.util.logging.Logger;
/**
 * Exception handler class that logs exceptions to the console.
 */
public class ExceptionHandler {
    private static final Logger logger = Logger.getLogger(ExceptionHandler.class.getName());

    public static void handleException(Exception e) {
        if (e instanceof LibraryException) {
            logger.log(Level.WARNING, e.getMessage(), e);
        } else {
            logger.log(Level.SEVERE, "Unexpected error occurred", e);
        }
    }
}
