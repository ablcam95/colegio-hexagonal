package com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.adapter;

import com.colegio.colegio_hexagonal.domain.model.Assignment;
import com.colegio.colegio_hexagonal.domain.port.out.AssignmentRepositoryPort;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.entity.AssignmentEntity;
import com.colegio.colegio_hexagonal.infrastructure.adapter.out.jpa.repository.AssignmentJpaRepository;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class AssignmentRepositoryAdapter implements AssignmentRepositoryPort {

    private final AssignmentJpaRepository jpaRepository;

    public AssignmentRepositoryAdapter(AssignmentJpaRepository jpaRepository) {
        this.jpaRepository = jpaRepository;
    }

    @Override
    public Assignment save(Assignment assignment) {
        AssignmentEntity entity = toEntity(assignment);
        AssignmentEntity saved = jpaRepository.save(entity);
        return toDomain(saved);
    }

    @Override
    public Optional<Assignment> findById(Long id) {
        return jpaRepository.findById(id).map(this::toDomain);
    }

    @Override
    public List<Assignment> findByCourseId(Long courseId) {
        return jpaRepository.findByCourseId(courseId)
                .stream().map(this::toDomain).toList();
    }

    private AssignmentEntity toEntity(Assignment a) {
        AssignmentEntity e = new AssignmentEntity();
        e.setId(a.getId());
        e.setCourseId(a.getCourseId());
        e.setTitulo(a.getTitulo());
        e.setDescripcion(a.getDescripcion());
        e.setFechaPublicacion(a.getFechaPublicacion());
        return e;
    }

    private Assignment toDomain(AssignmentEntity e) {
        return new Assignment(
                e.getId(),
                e.getCourseId(),
                e.getTitulo(),
                e.getDescripcion(),
                e.getFechaPublicacion()
        );
    }
}
