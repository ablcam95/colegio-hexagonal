package com.colegio.colegio_hexagonal.application.usecase;


import com.colegio.colegio_hexagonal.domain.model.Assignment;
import com.colegio.colegio_hexagonal.domain.port.in.CourseQueryUseCase;
import com.colegio.colegio_hexagonal.domain.port.out.AssignmentRepositoryPort;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CourseQueryUseCaseImpl implements CourseQueryUseCase {

    private final AssignmentRepositoryPort assignmentRepositoryPort;

    @Override
    public List<Assignment> obtenerTareasDeCurso(Long courseId) {
        return assignmentRepositoryPort.findByCourseId(courseId);
    }
}
