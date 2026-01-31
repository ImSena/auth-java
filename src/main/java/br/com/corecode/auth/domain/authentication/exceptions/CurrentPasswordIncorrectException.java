package br.com.corecode.auth.domain.authentication.exceptions;

public class CurrentPasswordIncorrectException extends AuthenticationException {
    public CurrentPasswordIncorrectException() {
        super("Current password is incorrect");
    }
}
