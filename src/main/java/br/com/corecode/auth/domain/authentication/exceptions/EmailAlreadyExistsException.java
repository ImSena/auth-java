package br.com.corecode.auth.domain.authentication.exceptions;

public class EmailAlreadyExistsException extends AuthenticationException{
    private final String email;

    public EmailAlreadyExistsException(String email){
        super("Email already exists: "+email);
        this.email = email;
    }

    public String getEmail(){
        return email;
    }
}
