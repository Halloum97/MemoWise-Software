package main.java.memoranda.API;

/**
 * Custom exception class to handle authentication-related errors.
 * <p>
 * This exception is thrown when authentication fails during interactions with the API.
 * It extends the {@link Exception} class, allowing for standard exception handling.
 * </p>
 */
public class AuthenticationException extends Exception{
    
    /**
     * Constructs a new AuthenticationException with the specified detail message.
     * 
     * @param message the detail message that explains the cause of the exception.
     */
    public AuthenticationException(String message) {
        super(message);
    }
}
