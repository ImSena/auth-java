package br.com.corecode.auth.domain.authentication;

import java.time.LocalDateTime;
import java.util.Objects;

public class LoginAttempt {
    private final LocalDateTime timestamp;
    private final boolean success;
    private final String ipAddress;

    public static LoginAttempt success(LocalDateTime timestamp, String ipAddress){
        return new LoginAttempt(timestamp, true, ipAddress);
    }

    public static LoginAttempt failure(LocalDateTime timestamp, String ipAddress){
        return new LoginAttempt(timestamp, false, ipAddress);
    }

    private LoginAttempt(LocalDateTime timestamp, boolean success, String ipAddress){
        this.timestamp = Objects.requireNonNull(timestamp, "timestamp cannot be null");
        this.success = success;
        this.ipAddress = ipAddress;
    }

    public boolean wasInLastMinutes(int minutes){
        LocalDateTime cutoff = LocalDateTime.now().minusMinutes(minutes);
        return timestamp.isAfter(cutoff);
    }

    public boolean isSuccess(){
        return success;
    }

    public LocalDateTime getTimestamp(){
        return timestamp;
    }

    public String getIpAddress(){
        return ipAddress;
    }
}
