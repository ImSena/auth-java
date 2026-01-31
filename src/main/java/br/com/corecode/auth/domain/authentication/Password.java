package br.com.corecode.auth.domain.authentication;

public class Password {
    private static final int MIN_LENGTH = 8;

    private final String value;

    public Password(String value){
        if(value == null || value.length() < MIN_LENGTH){
            throw new IllegalArgumentException(
                "Password must have at least " + MIN_LENGTH + " characters"
            );
        }

        if(!hasLetterAndNumber(value)){
            throw new IllegalArgumentException(
                "Password must contain at least one letter and one number"
            );
        }

        this.value = value;
    }

    private boolean hasLetterAndNumber(String password){
        boolean hasLetter = password.chars().anyMatch(Character::isLetter);
        boolean hasDigit = password.chars().anyMatch(Character::isDigit);
        return hasLetter && hasDigit;
    }

    public String getValue(){
        return value;
    }
}
