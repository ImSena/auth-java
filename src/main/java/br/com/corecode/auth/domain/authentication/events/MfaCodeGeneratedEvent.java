package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class MfaCodeGeneratedEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime generatedAt;
    
    public MfaCodeGeneratedEvent(UserId userId, LocalDateTime generatedAt) {
        super();
        this.userId = userId;
        this.generatedAt = generatedAt;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getGeneratedAt() {
        return generatedAt;
    }
    
    @Override
    public String toString() {
        return "MfaCodeGeneratedEvent{" +
                "userId=" + userId +
                ", generatedAt=" + generatedAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
