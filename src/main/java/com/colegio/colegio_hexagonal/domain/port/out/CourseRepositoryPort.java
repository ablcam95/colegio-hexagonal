package com.colegio.colegio_hexagonal.domain.port.out;

import com.colegio.colegio_hexagonal.domain.model.Course;

import java.util.List;
import java.util.Optional;

public interface CourseRepositoryPort {
    Course save(Course course);

    Optional<Course> findById(Long id);

    List<Course> findAll();
}
