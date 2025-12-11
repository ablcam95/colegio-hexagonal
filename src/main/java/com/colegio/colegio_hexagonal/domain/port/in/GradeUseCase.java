package com.colegio.colegio_hexagonal.domain.port.in;

public interface GradeUseCase {

    void registrarNota(Long studentId, Long courseId, double nota);
}
