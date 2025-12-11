package com.colegio.colegio_hexagonal.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class Course {
    private Long id;
    private String nombre;
    private String descripcion;
    private Long teacherId;
}
