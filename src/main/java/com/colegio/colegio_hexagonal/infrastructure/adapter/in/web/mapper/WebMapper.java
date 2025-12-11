package com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.mapper;

import com.colegio.colegio_hexagonal.domain.model.Assignment;
import com.colegio.colegio_hexagonal.infrastructure.adapter.in.web.dto.AssignmentRequestDto;
import org.springframework.stereotype.Component;

@Component
public class WebMapper {
    public Assignment toAssignmentDomain(Long courseId, AssignmentRequestDto dto) {
        return new Assignment(
                courseId,
                dto.getTitulo(),
                dto.getDescripcion(),
                dto.getFechaPublicacion()
        );
    }
}
