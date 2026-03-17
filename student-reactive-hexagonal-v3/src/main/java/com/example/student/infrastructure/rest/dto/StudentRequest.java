
package com.example.student.infrastructure.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * DTO usado para crear o actualizar estudiantes.
 */
@Data
@Schema(description="Datos para crear o actualizar un estudiante")
public class StudentRequest {

    @Schema(example="Juan")
    private String name;

    @Schema(example="juan@email.com")
    private String email;

    @Schema(example="20")
    private Integer age;

}
