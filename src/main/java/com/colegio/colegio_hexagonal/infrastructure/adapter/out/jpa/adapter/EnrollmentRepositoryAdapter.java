package com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.adapter;

import com.colegio.colegio_hexagonal.domain.model.Enrollment;
import com.colegio.colegio_hexagonal.domain.port.out.EnrollmentRepositoryPort;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.entity.EnrollmentEntity;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.repository.EnrollmentJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class EnrollmentRepositoryAdapter implements EnrollmentRepositoryPort {

    private final EnrollmentJpaRepository jpaRepository;

    public EnrollmentRepositoryAdapter(EnrollmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Enrollment save(Enrollment enrollment) {
        EnrollmentEntity entity = toEntity(enrollment);
        EnrollmentEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Enrollment> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId) {
        return jpaRepository.findByStudentIdAndCourseId(studentId, courseId)
                .map(this::toDomain);
    }

    @Override
    public List<Enrollment> findByStudentId(Long studentId) {
        return jpaRepository.findByStudentId(studentId)
                .stream().map(this::toDomain).toList();
    }

    private EnrollmentEntity toEntity(Enrollment e) {
        EnrollmentEntity entity = new EnrollmentEntity();
        entity.setId(e.getId());
        entity.setStudentId(e.getStudentId());
        entity.setCourseId(e.getCourseId());
        entity.setGrade(e.getGrade());
        return entity;
    }

    private Enrollment toDomain(EnrollmentEntity e) {
        return new Enrollment(
                e.getId(),
                e.getStudentId(),
                e.getCourseId(),
                e.getGrade()
        );
    }
}
