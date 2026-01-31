package br.com.corecode.auth.domain.authentication;

public enum AccountStatus {
    ACTIVE,
    LOCKED,
    INACTIVE,
    PENDING_ACTIVATION;

    public boolean canLogin(){
        return this == ACTIVE;
    }

    public boolean isBlocked(){
        return this == LOCKED || this == INACTIVE;
    }
}
