package com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.adapter;

import com.colegio.colegio_hexagonal.domain.model.Course;
import com.colegio.colegio_hexagonal.domain.port.out.CourseRepositoryPort;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.entity.CourseEntity;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.repository.CourseJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class CourseRepositoryAdapter implements CourseRepositoryPort {

    private final CourseJpaRepository jpaRepository;

    public CourseRepositoryAdapter(CourseJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Course save(Course course) {
        CourseEntity entity = toEntity(course);
        CourseEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Course> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Course> findAll() {
        return jpaRepository.findAll()
                .stream().map(this::toDomain).toList();
    }

    private CourseEntity toEntity(Course c) {
        CourseEntity e = new CourseEntity();
        e.setId(c.getId());
        e.setNombre(c.getNombre());
        e.setDescripcion(c.getDescripcion());
        e.setTeacherId(c.getTeacherId());
        return e;
    }

    private Course toDomain(CourseEntity e) {
        return new Course(
                e.getId(),
                e.getNombre(),
                e.getDescripcion(),
                e.getTeacherId()
        );
    }
}
