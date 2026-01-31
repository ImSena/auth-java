package br.com.corecode.auth.domain.authentication.exceptions;

public class MfaCodeNotFoundException extends AuthenticationException {
    public MfaCodeNotFoundException(String message) {
        super(message);
    }
}
