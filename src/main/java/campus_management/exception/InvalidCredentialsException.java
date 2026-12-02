package campus_management.exception;

// Custom exception used when login credentials are incorrect
public class InvalidCredentialsException extends RuntimeException {

    public InvalidCredentialsException(String message) {
        super(message);
    }
}