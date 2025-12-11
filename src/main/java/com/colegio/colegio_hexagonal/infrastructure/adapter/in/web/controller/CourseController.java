package com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.controller;


import com.colegio.colegio_hexagonal.domain.model.Assignment;
import com.colegio.colegio_hexagonal.domain.port.in.CourseQueryUseCase;
import com.colegio.colegio_hexagonal.domain.port.out.AssignmentRepositoryPort;
import com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.dto.AssignmentRequestDto;
import com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.mapper.WebMapper;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@AllArgsConstructor
@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseQueryUseCase courseQueryUseCase;
    private final AssignmentRepositoryPort assignmentRepositoryPort;
    private final WebMapper webMapper;



    @GetMapping("/{courseId}/assignments")
    public ResponseEntity<Map<String, Object>> getAssignments(@PathVariable Long courseId) {
        List<Assignment> assignments = courseQueryUseCase.obtenerTareasDeCurso(courseId);

        Map<String, Object> body = Map.of(
                "mensaje", "Tareas obtenidas con éxito",
                "data", assignments
        );

        return ResponseEntity.ok(body);
    }

    @PostMapping("/{courseId}/assignments")
    public ResponseEntity<Map<String, Object>> crearAssignment(@PathVariable Long courseId,
                                                               @RequestBody AssignmentRequestDto request) {
        Assignment assignment = webMapper.toAssignmentDomain(courseId, request);
        Assignment saved = assignmentRepositoryPort.save(assignment);

        Map<String, Object> body = Map.of(
                "mensaje", "Tarea creada con éxito",
                "data", saved
        );

        return ResponseEntity.ok(body);
    }

}
