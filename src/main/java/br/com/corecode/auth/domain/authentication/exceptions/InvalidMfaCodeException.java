package br.com.corecode.auth.domain.authentication.exceptions;

public class InvalidMfaCodeException extends AuthenticationException {
    public InvalidMfaCodeException(String message) {
        super(message);
    }
}
