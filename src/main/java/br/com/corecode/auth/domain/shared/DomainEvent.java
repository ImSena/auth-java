package br.com.corecode.auth.domain.shared;

import java.time.LocalDateTime;
import java.util.UUID;

public interface DomainEvent {
    UUID getEventId();
    LocalDateTime getOccurredOn();

    default String getEventType(){
        return this.getClass().getSimpleName();
    }
    
}
