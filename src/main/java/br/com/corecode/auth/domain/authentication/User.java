package br.com.corecode.auth.domain.authentication;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

import br.com.corecode.auth.domain.authentication.events.AccountActivatedEvent;
import br.com.corecode.auth.domain.authentication.events.AccountLockedEvent;
import br.com.corecode.auth.domain.authentication.events.MfaCodeGeneratedEvent;
import br.com.corecode.auth.domain.authentication.events.MfaDisabledEvent;
import br.com.corecode.auth.domain.authentication.events.MfaEnabledEvent;
import br.com.corecode.auth.domain.authentication.events.PasswordChangedEvent;
import br.com.corecode.auth.domain.authentication.events.UserAuthenticatedEvent;
import br.com.corecode.auth.domain.authentication.events.UserCreatedEvent;
import br.com.corecode.auth.domain.authentication.exceptions.AccountLockedException;
import br.com.corecode.auth.domain.authentication.exceptions.AccountNotActiveException;
import br.com.corecode.auth.domain.authentication.exceptions.InvalidCredentialsException;
import br.com.corecode.auth.domain.authentication.exceptions.InvalidMfaCodeException;
import br.com.corecode.auth.domain.authentication.exceptions.MfaCodeNotFoundException;
import br.com.corecode.auth.domain.shared.DomainEvent;

public class User {
    private final UserId id;
    private final Email email;
    private PasswordHash passwordHash;
    private AccountStatus status;
    private boolean mfaEnabled;
    private MfaCode currentMfaCode;

    private final List<LoginAttempt> loginAttempts;
    private LocalDateTime lockedUntil;

    private LocalDateTime lastLoginAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    private final List<DomainEvent> domainEvents;

    public static User create(Email email, Password password) {
        User user = new User(
                UserId.generate(),
                email,
                PasswordHash.fromPassword(password),
                AccountStatus.PENDING_ACTIVATION,
                false,
                null,
                new ArrayList<>(),
                null,
                null,
                LocalDateTime.now(),
                LocalDateTime.now(),
                new ArrayList<>());

        user.addDomainEvent(new UserCreatedEvent(user.id, user.email, LocalDateTime.now()));

        return user;
    }

    public User(
            UserId id,
            Email email,
            PasswordHash passwordHash,
            AccountStatus status,
            boolean mfaEnabled,
            MfaCode currentMfaCode,
            List<LoginAttempt> loginAttempts,
            LocalDateTime lockedUntil,
            LocalDateTime lastLoginAt,
            LocalDateTime createdAt,
            LocalDateTime updatedAt,
            List<DomainEvent> domainEvents) {
        this.id = Objects.requireNonNull(id, "UserId cannot be null");
        this.email = Objects.requireNonNull(email, "Email cannot be null");
        this.passwordHash = Objects.requireNonNull(passwordHash, "PasswordHash cannot be null");
        this.status = Objects.requireNonNull(status, "AccountStatus cannot be null");
        this.mfaEnabled = mfaEnabled;
        this.currentMfaCode = currentMfaCode;
        this.loginAttempts = loginAttempts != null ? loginAttempts : new ArrayList<>();
        this.lockedUntil = lockedUntil;
        this.lastLoginAt = lastLoginAt;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.domainEvents = domainEvents != null ? domainEvents : new ArrayList<>();
    }

    public boolean authenticate(Password password, String ipAddress){
        if(isLocked()){
            throw new AccountLockedException(
                "Account locked until "+ lockedUntil + ". Too many failed attempts."
            );
        }

        if(!status.canLogin()){
            throw new AccountNotActiveException(
                "Account status is "+status+". Cannot login."
            );
        }

        if(!passwordHash.matches(password)){
            registerFailedAttempt(ipAddress);
            checkAndApplyLockIfNeeded();
            throw new InvalidCredentialsException("Invalid email or password");
        }

        registerSuccessfulAttempt(ipAddress);

        if(mfaEnabled){
            generateMfaCode();
            addDomainEvent(new MfaCodeGeneratedEvent(this.id, LocalDateTime.now()));
            return false;
        }

        completeLogin();
        return true;
    }

    public void validateMfaCode(String code) {
        if (currentMfaCode == null) {
            throw new MfaCodeNotFoundException("No MFA code was generated");
        }

        if (!currentMfaCode.matches(code)) {
            throw new InvalidMfaCodeException("Invalid or expired MFA code");
        }

        currentMfaCode = null;
        completeLogin();
    }

    private void completeLogin() {
        this.lastLoginAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        addDomainEvent(new UserAuthenticatedEvent(this.id, this.lastLoginAt));
    }

    private void registerFailedAttempt(String ipAddress) {
        this.loginAttempts.add(LoginAttempt.failure(LocalDateTime.now(), ipAddress));
        this.updatedAt = LocalDateTime.now();
    }

    private void registerSuccessfulAttempt(String ipAddress) {
        this.loginAttempts.clear();
        this.loginAttempts.add(LoginAttempt.success(LocalDateTime.now(), ipAddress));
        this.updatedAt = LocalDateTime.now();
    }

    private void checkAndApplyLockIfNeeded() {
        long recentFailures = loginAttempts.stream()
                .filter(attempt -> !attempt.isSuccess())
                .filter(attempt -> attempt.wasInLastMinutes(15))
                .count();

        if (recentFailures >= 3) {
            lockAccount();
        }
    }

    private void lockAccount() {
        this.status = AccountStatus.LOCKED;
        this.lockedUntil = LocalDateTime.now().plusMinutes(30);
        this.updatedAt = LocalDateTime.now();
        addDomainEvent(new AccountLockedEvent(this.id, this.lockedUntil));
    }

    private boolean isLocked() {
        if (status == AccountStatus.LOCKED && lockedUntil != null) {
            if (LocalDateTime.now().isAfter(lockedUntil)) {
                unLockedAccount();
                return false;
            }

            return true;
        }

        return false;
    }

    private void unLockedAccount() {
        this.status = AccountStatus.ACTIVE;
        this.lockedUntil = null;
        this.loginAttempts.clear();
        this.updatedAt = LocalDateTime.now();
    }

    private void generateMfaCode() {
        this.currentMfaCode = MfaCode.generate();
        this.updatedAt = LocalDateTime.now();
    }

    public void activate() {
        if (status == AccountStatus.ACTIVE) {
            throw new IllegalStateException("Account is already active");
        }
        this.status = AccountStatus.ACTIVE;
        this.updatedAt = LocalDateTime.now();
        addDomainEvent(new AccountActivatedEvent(this.id, LocalDateTime.now()));
    }

    public void enableMfa() {
        if (mfaEnabled) {
            throw new IllegalStateException("MFA is already enabled");
        }
        this.mfaEnabled = true;
        this.updatedAt = LocalDateTime.now();
        addDomainEvent(new MfaEnabledEvent(this.id, LocalDateTime.now()));
    }

    public void disableMfa() {
        if (!mfaEnabled) {
            throw new IllegalStateException("MFA is already disabled");
        }
        this.mfaEnabled = false;
        this.currentMfaCode = null;
        this.updatedAt = LocalDateTime.now();
        addDomainEvent(new MfaDisabledEvent(this.id, LocalDateTime.now()));
    }

    public void changePassword(Password currentPassword, Password newPassword) {
        if (!passwordHash.matches(currentPassword)) {
            throw new InvalidCredentialsException("Current password is incorrect");
        }

        PasswordHash newHash = PasswordHash.fromPassword(newPassword);
        if (newHash.equals(this.passwordHash)) {
            throw new IllegalArgumentException("New password must be different from current password");
        }

        this.passwordHash = newHash;
        this.updatedAt = LocalDateTime.now();
        addDomainEvent(new PasswordChangedEvent(this.id, LocalDateTime.now()));
    }

    private void addDomainEvent(DomainEvent event) {
        this.domainEvents.add(event);
    }

    public List<DomainEvent> getDomainEvents() {
        return Collections.unmodifiableList(domainEvents);
    }

    public void clearDomainEvents() {
        this.domainEvents.clear();
    }

    public UserId getId() { 
        return id; 
    }
    public Email getEmail() { 
        return email; 
    }
    public PasswordHash getPasswordHash() {
         return passwordHash; 
        }
    public AccountStatus getStatus() { 
        return status; 
    }
    public boolean isMfaEnabled() { 
        return mfaEnabled; 
    }
    public MfaCode getCurrentMfaCode() {
         return currentMfaCode; 
        }
    public List<LoginAttempt> getLoginAttempts() { 
        return Collections.unmodifiableList(loginAttempts); 
    }
    public LocalDateTime getLockedUntil() { 
        return lockedUntil;
    }
    public LocalDateTime getLastLoginAt() { 
        return lastLoginAt; 
    }
    public LocalDateTime getCreatedAt() { 
        return createdAt; 
    }
    public LocalDateTime getUpdatedAt() { 
        return updatedAt; 
    }
}
