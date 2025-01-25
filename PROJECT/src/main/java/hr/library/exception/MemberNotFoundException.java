package hr.library.exception;
/**
 * Exception thrown when an error occurs in the library.
 */
public class MemberNotFoundException extends LibraryException {
    public MemberNotFoundException(String message) {
        super(message);
    }
}
