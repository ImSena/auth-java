package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class AccountLockedEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime lockedUntil;
    
    public AccountLockedEvent(UserId userId, LocalDateTime lockedUntil) {
        super();
        this.userId = userId;
        this.lockedUntil = lockedUntil;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getLockedUntil() {
        return lockedUntil;
    }
    
    @Override
    public String toString() {
        return "AccountLockedEvent{" +
                "userId=" + userId +
                ", lockedUntil=" + lockedUntil +
                ", eventId=" + getEventId() +
                '}';
    }
}
