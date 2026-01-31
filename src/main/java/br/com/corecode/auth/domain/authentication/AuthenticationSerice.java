package br.com.corecode.auth.domain.authentication;

import br.com.corecode.auth.domain.authentication.exceptions.EmailAlreadyExistsException;
import br.com.corecode.auth.domain.authentication.exceptions.UserNotFoundException;

public class AuthenticationSerice {

    private final UserRepository userRepository;

    public AuthenticationSerice(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User registerUser(Email email, Password password) {
        if (userRepository.existsByEmail(email)) {
            throw new EmailAlreadyExistsException(email.getValue());
        }

        User newUser = User.create(email, password);

        return userRepository.save(newUser);
    }

    public User login(Email email, Password password, String ipAddress) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> UserNotFoundException.byEmail(email.getValue()));

        user.authenticate(password, ipAddress);

        return userRepository.save(user);
    }

    public User validateMfaCode(UserId userId, String mfaCode) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        user.validateMfaCode(mfaCode);

        return userRepository.save(user);
    }

    public User activateAccount(UserId userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        user.activate();

        return userRepository.save(user);
    }

    public User enableMfa(UserId userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        user.enableMfa();

        return userRepository.save(user);
    }

    public User disableMfa(UserId userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        user.disableMfa();

        return userRepository.save(user);
    }

    public User changePassword(
            UserId userId,
            Password currentPassword,
            Password newPassword) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));

        user.changePassword(currentPassword, newPassword);

        return userRepository.save(user);
    }

    public User findByEmail(Email email) {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> UserNotFoundException.byEmail(email.getValue()));
    }

    public User findById(UserId userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> UserNotFoundException.byId(userId.toString()));
    }
}
