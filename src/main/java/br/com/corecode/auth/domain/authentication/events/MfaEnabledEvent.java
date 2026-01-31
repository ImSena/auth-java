package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class MfaEnabledEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime enabledAt;
    
    public MfaEnabledEvent(UserId userId, LocalDateTime enabledAt) {
        super();
        this.userId = userId;
        this.enabledAt = enabledAt;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getEnabledAt() {
        return enabledAt;
    }
    
    @Override
    public String toString() {
        return "MfaEnabledEvent{" +
                "userId=" + userId +
                ", enabledAt=" + enabledAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
