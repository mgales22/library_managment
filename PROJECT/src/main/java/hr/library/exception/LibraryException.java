package hr.library.exception;
/**
 * Exception thrown when an error occurs in the library.
 */
public class LibraryException extends RuntimeException {
    public LibraryException(String message) {
        super(message);
    }
}
