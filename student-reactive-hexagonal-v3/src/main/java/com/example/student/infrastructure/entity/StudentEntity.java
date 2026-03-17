
package com.example.student.infrastructure.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

/**
 * Entidad que representa la tabla students.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table("students")
public class StudentEntity {

    @Id
    private String id;

    private String name;

    private String email;

    private Integer age;

}
