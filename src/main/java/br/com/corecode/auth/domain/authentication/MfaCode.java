package br.com.corecode.auth.domain.authentication;

import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Objects;

public class MfaCode {
    private static final int CODE_LENGTH = 6;
    private static final int VALIDITY_MINUTES = 5;
    private static final SecureRandom RANDOM = new SecureRandom();
    
    private final String code;
    private final LocalDateTime expiresAt;
    
    private MfaCode(String code, LocalDateTime expiresAt) {
        this.code = code;
        this.expiresAt = expiresAt;
    }

    public static MfaCode generate() {
        String code = String.format("%06d", RANDOM.nextInt(1000000));
        LocalDateTime expiresAt = LocalDateTime.now().plusMinutes(VALIDITY_MINUTES);
        return new MfaCode(code, expiresAt);
    }

    public static MfaCode from(String code, LocalDateTime expiresAt) {
        if (code == null || code.length() != CODE_LENGTH) {
            throw new IllegalArgumentException("MFA code must have " + CODE_LENGTH + " digits");
        }
        return new MfaCode(code, expiresAt);
    }
    
    public boolean isValid() {
        return LocalDateTime.now().isBefore(expiresAt);
    }
    
    public boolean matches(String providedCode) {
        return isValid() && this.code.equals(providedCode);
    }
    
    public String getCode() {
        return code;
    }
    
    public LocalDateTime getExpiresAt() {
        return expiresAt;
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof MfaCode)) return false;
        MfaCode mfaCode = (MfaCode) obj;
        return code.equals(mfaCode.code);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(code);
    }
}
