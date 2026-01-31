package br.com.corecode.auth.domain.authentication.exceptions;

public class UserNotFoundException extends AuthenticationException {
    public UserNotFoundException(String message) {
        super(message);
    }
    
    public static UserNotFoundException byEmail(String email) {
        return new UserNotFoundException("User not found with email: " + email);
    }
    
    public static UserNotFoundException byId(String id) {
        return new UserNotFoundException("User not found with id: " + id);
    }
}