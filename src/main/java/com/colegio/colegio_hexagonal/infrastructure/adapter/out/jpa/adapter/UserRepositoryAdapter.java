package com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.adapter;


import com.colegio.colegio_hexagonal.domain.model.User;
import com.colegio.colegio_hexagonal.domain.model.UserType;
import com.colegio.colegio_hexagonal.domain.port.out.UserRepositoryPort;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.entity.UserEntity;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.repository.UserJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserRepositoryAdapter implements UserRepositoryPort {

    private final UserJpaRepository jpaRepository;

    public UserRepositoryAdapter(UserJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public User save(User user) {
        UserEntity entity = toEntity(user);
        UserEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<User> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<User> findAll() {
        return jpaRepository.findAll()
                .stream().map(this::toDomain).toList();
    }

    private UserEntity toEntity(User user) {
        UserEntity e = new UserEntity();
        e.setId(user.getId());
        e.setNombre(user.getNombre());
        e.setEmail(user.getEmail());
        e.setTipo(user.getTipo().name());
        return e;
    }

    private User toDomain(UserEntity e) {
        return new User(
                e.getId(),
                e.getNombre(),
                e.getEmail(),
                UserType.valueOf(e.getTipo())
        );
    }
}
