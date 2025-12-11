package com.colegio.colegio_hexagonal.domain.port.out;

import com.colegio.colegio_hexagonal.domain.model.User;

import java.util.List;
import java.util.Optional;

public interface UserRepositoryPort {
    User save(User user);

    Optional<User> findById(Long id);

    List<User> findAll();
}
