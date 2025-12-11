package com.colegio.colegio_hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Assignment {
    private Long id;
    private Long courseId;
    private String titulo;
    private String descripcion;
    private LocalDate fechaPublicacion;

    public Assignment(Long courseId, String titulo, String descripcion, LocalDate fechaPublicacion) {
    }
}
