package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class MfaDisabledEvent extends BaseDomainEvent {
    private final UserId userId;
    private final LocalDateTime disabledAt;
    
    public MfaDisabledEvent(UserId userId, LocalDateTime disabledAt) {
        super();
        this.userId = userId;
        this.disabledAt = disabledAt;
    }
    
    public UserId getUserId() {
        return userId;
    }
    
    public LocalDateTime getDisabledAt() {
        return disabledAt;
    }
    
    @Override
    public String toString() {
        return "MfaDisabledEvent{" +
                "userId=" + userId +
                ", disabledAt=" + disabledAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
