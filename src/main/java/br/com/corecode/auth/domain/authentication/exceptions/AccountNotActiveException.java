package br.com.corecode.auth.domain.authentication.exceptions;

public class AccountNotActiveException extends AuthenticationException {
    public AccountNotActiveException(String message){
        super(message);
    }
}
