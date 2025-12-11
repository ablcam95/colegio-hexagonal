package com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class AssignmentRequestDto {
    private String titulo;
    private String descripcion;
    private LocalDate fechaPublicacion;

}
