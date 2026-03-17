
package com.example.student.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Modelo de dominio que representa un estudiante.
 *
 * Este modelo pertenece a la capa de dominio y contiene
 * únicamente información del negocio.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    /** Identificador del estudiante */
    private String id;

    /** Nombre del estudiante */
    private String name;

    /** Email del estudiante */
    private String email;

    /** Edad */
    private Integer age;

}
