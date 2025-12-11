package com.colegio.colegio_hexagonal.application.usecase;


import com.colegio.colegio_hexagonal.domain.model.Enrollment;
import com.colegio.colegio_hexagonal.domain.port.in.GradeUseCase;
import com.colegio.colegio_hexagonal.domain.port.out.EnrollmentRepositoryPort;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class GradeUseCaseImpl implements GradeUseCase {

    private final EnrollmentRepositoryPort enrollmentRepositoryPort;


    @Override
    @Transactional
    public void registrarNota(Long studentId, Long courseId, double nota) {
        if (nota < 0.0 || nota > 5.0) {
            throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0");
        }

        Enrollment enrollment = enrollmentRepositoryPort
                .findByStudentIdAndCourseId(studentId, courseId)
                .orElseThrow(() ->
                        new IllegalArgumentException("El estudiante no está matriculado en el curso"));

        enrollment.asignarNota(nota);
        enrollmentRepositoryPort.save(enrollment);
    }
}
