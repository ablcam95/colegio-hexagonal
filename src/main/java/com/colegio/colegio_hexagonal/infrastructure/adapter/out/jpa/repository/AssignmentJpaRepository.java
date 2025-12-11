package com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.repository;

import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.entity.AssignmentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AssignmentJpaRepository extends JpaRepository<AssignmentEntity, Long> {

    List<AssignmentEntity> findByCourseId(Long courseId);
}
