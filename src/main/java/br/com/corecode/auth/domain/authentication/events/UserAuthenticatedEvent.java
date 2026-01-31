package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class UserAuthenticatedEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime authenticatedAt;
    
    public UserAuthenticatedEvent(UserId userId, LocalDateTime authenticatedAt) {
        super();
        this.userId = userId;
        this.authenticatedAt = authenticatedAt;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getAuthenticatedAt() {
        return authenticatedAt;
    }
    
    @Override
    public String toString() {
        return "UserAuthenticatedEvent{" +
                "userId=" + userId +
                ", authenticatedAt=" + authenticatedAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
