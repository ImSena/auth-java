package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class PasswordChangedEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime changedAt;
    
    public PasswordChangedEvent(UserId userId, LocalDateTime changedAt) {
        super();
        this.userId = userId;
        this.changedAt = changedAt;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getChangedAt() {
        return changedAt;
    }
    
    @Override
    public String toString() {
        return "PasswordChangedEvent{" +
                "userId=" + userId +
                ", changedAt=" + changedAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
