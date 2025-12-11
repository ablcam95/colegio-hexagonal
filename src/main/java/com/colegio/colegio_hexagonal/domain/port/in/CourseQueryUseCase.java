package com.colegio.colegio_hexagonal.domain.port.in;

import com.colegio.colegio_hexagonal.domain.model.Assignment;

import java.util.List;

public interface CourseQueryUseCase {

    List<Assignment> obtenerTareasDeCurso(Long courseId);

}
