package com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.repository;

import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserJpaRepository extends JpaRepository<UserEntity, Long> {

    }


