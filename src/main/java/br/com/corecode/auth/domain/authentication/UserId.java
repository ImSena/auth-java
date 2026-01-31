package br.com.corecode.auth.domain.authentication;

import java.util.Objects;
import java.util.UUID;

public class UserId {
    private final UUID value;

    public static UserId generate(){
        return new UserId(UUID.randomUUID());
    }

    public static UserId from(UUID value){
        return new UserId(value);
    }

    public static UserId from(String value){
        try{
            return new UserId(UUID.fromString(value));
        }catch(IllegalArgumentException e){
            throw new IllegalArgumentException("Invalid UserId format: "+value);
        }
    }

    private UserId(UUID value){
        this.value = Objects.requireNonNull(value, "UserId cannot be null");
    }

    public UUID getValue(){
        return value;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;

        if(!(obj instanceof UserId)) return false;

        UserId userId = (UserId) obj;
        return value.equals(userId.value);
    }

    @Override
    public int hashCode(){
        return Objects.hash(value);
    }

    @Override
    public String toString(){
        return value.toString();
    }
}
