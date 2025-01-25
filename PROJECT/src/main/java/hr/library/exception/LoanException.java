package hr.library.exception;
/**
 * Exception thrown when an error occurs in the library.
 */
public class LoanException extends LibraryException {
    public LoanException(String message) {
        super(message);
    }
}