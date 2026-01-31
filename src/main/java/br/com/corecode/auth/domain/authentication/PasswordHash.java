package br.com.corecode.auth.domain.authentication;

import java.util.Objects;

import org.springframework.security.crypto.bcrypt.BCrypt;

public class PasswordHash {
    private final String hash;

    private PasswordHash(String hash){
        this.hash = Objects.requireNonNull(hash, "Hash connot be null");
    }

    public static PasswordHash fromPassword(Password password){
        String hashGenerated = BCrypt.hashpw(password.getValue(), BCrypt.gensalt(12));
        return new PasswordHash(hashGenerated);
    }

    public static PasswordHash fromHash(String hash){
        if(hash == null || hash.isBlank()){
            throw new IllegalArgumentException("Hash cannot be empty");
        }

        return new PasswordHash(hash);
    }

    public boolean matches(Password password){
        return BCrypt.checkpw(password.getValue(), this.hash);
    }

    public String getHash() {
        return hash;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof PasswordHash)) return false;
        PasswordHash that = (PasswordHash) obj;
        return hash.equals(that.hash);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(hash);
    }
}
