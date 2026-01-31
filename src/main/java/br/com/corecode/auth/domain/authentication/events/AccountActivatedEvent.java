package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class AccountActivatedEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime activatedAt;
    
    public AccountActivatedEvent(UserId userId, LocalDateTime activatedAt) {
        super();
        this.userId = userId;
        this.activatedAt = activatedAt;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getActivatedAt() {
        return activatedAt;
    }
    
    @Override
    public String toString() {
        return "AccountActivatedEvent{" +
                "userId=" + userId +
                ", activatedAt=" + activatedAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
