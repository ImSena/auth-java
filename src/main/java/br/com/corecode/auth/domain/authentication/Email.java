package br.com.corecode.auth.domain.authentication;

import java.util.Objects;
import java.util.regex.Pattern;

public class Email {
    private static final Pattern EMAIL_PATTERN = Pattern.compile(
        "^[A-Za-z0-9+_.-]+@[A-za-z0-9.-]+\\.[A-Za-z]{2,}$"
    );

    private final String value;

    public Email(String value){
        if(value == null || value.isBlank()){
            throw new IllegalArgumentException("Email cannot be empty");
        }

        String normalized = value.toLowerCase().trim();

        if(!EMAIL_PATTERN.matcher(normalized).matches()){
            throw new IllegalArgumentException("Invalid email format: "+value);
        }

        this.value = normalized;
    }

    public String getValue(){
        return value;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Email)) return false;
        Email email = (Email) obj;
        return value.equals(email.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(value);
    }
    
    @Override
    public String toString() {
        return value;
    }
}
