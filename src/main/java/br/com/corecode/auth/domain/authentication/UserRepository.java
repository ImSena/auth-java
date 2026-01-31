package br.com.corecode.auth.domain.authentication;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(UserId id);

    Optional<User> findByEmail(Email email);

    User save(User save);

    void delete(User user);

    boolean existsByEmail(Email email);

    long count();
}
