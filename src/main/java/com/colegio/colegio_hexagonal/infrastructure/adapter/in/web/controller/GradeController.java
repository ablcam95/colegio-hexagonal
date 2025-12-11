package com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.controller;

import com.colegio.colegio_hexagonal.domain.port.in.GradeUseCase;
import com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.dto.GradeRequestDto;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@AllArgsConstructor
@RestController
@RequestMapping("/api/courses/{courseId}/students/{studentId}/grades")
public class GradeController {

    private final GradeUseCase gradeUseCase;

    @PostMapping
    public ResponseEntity<String> registrarNota(@PathVariable Long courseId,
                                              @PathVariable Long studentId,
                                              @Valid @RequestBody GradeRequestDto request) {
        gradeUseCase.registrarNota(studentId, courseId, request.getNota());
        return ResponseEntity.ok("Nota guardada con éxito");

    }
}
