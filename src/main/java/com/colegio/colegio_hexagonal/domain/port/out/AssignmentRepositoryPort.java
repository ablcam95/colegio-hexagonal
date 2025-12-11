package com.colegio.colegio_hexagonal.domain.port.out;

import com.colegio.colegio_hexagonal.domain.model.Assignment;

import java.util.List;
import java.util.Optional;

public interface AssignmentRepositoryPort {

    Assignment save(Assignment assignment);

    Optional<Assignment> findById(Long id);

    List<Assignment> findByCourseId(Long courseId);
}
