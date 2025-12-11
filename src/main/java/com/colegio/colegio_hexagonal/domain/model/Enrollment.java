package com.colegio.colegio_hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Enrollment {
    private Long id;
    private Long studentId;
    private Long courseId;
    private Double grade;

    public void asignarNota(double nuevaNota) {
//        if (nuevaNota < 0.0 || nuevaNota > 5.0) {
//            throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0");
//        }
        this.grade = nuevaNota;
    }
}
