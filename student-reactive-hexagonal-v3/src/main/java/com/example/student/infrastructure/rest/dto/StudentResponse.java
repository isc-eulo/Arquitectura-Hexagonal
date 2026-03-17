
package com.example.student.infrastructure.rest.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * DTO de respuesta enviado al cliente.
 */
@Data
@AllArgsConstructor
@Schema(description="Respuesta con información del estudiante")
public class StudentResponse {

    private String id;
    private String name;
    private String email;
    private Integer age;

}
