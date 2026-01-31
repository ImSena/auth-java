package br.com.corecode.auth.domain.authentication.events;

import java.time.LocalDateTime;

import br.com.corecode.auth.domain.authentication.Email;
import br.com.corecode.auth.domain.authentication.UserId;
import br.com.corecode.auth.domain.shared.BaseDomainEvent;

public class UserCreatedEvent extends BaseDomainEvent {
    private final UserId userId;
    private final Email email;
    private final LocalDateTime createdAt;

    public UserCreatedEvent(UserId userId, Email email, LocalDateTime createdAt) {
        super();
        this.userId = userId;
        this.email = email;
        this.createdAt = createdAt;
    }

    public UserId getUserId() {
        return userId;
    }

    public Email getEmail() {
        return email;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    @Override
    public String toString() {
        return "UserCreatedEvent{" +
                "userId=" + userId +
                ", email=" + email +
                ", createdAt=" + createdAt +
                ", eventId=" + getEventId() +
                '}';
    }
}
