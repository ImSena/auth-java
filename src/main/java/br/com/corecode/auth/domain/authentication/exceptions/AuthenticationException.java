package br.com.corecode.auth.domain.authentication.exceptions;

public class AuthenticationException extends RuntimeException{
    public AuthenticationException(String message){
        super(message);
    }

    public AuthenticationException(String message, Throwable cause){
        super(message, cause);
    }

}
