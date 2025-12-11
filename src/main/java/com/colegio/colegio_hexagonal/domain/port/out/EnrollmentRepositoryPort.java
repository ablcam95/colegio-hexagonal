package com.colegio.colegio_hexagonal.domain.port.out;

import com.colegio.colegio_hexagonal.domain.model.Enrollment;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepositoryPort {
    Enrollment save(Enrollment enrollment);

    Optional<Enrollment> findById(Long id);

    Optional<Enrollment> findByStudentIdAndCourseId(Long studentId, Long courseId);

    List<Enrollment> findByStudentId(Long studentId);
}
