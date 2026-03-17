
package com.example.student.infrastructure.repository;

import com.example.student.infrastructure.entity.StudentEntity;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;

/**
 * Repositorio reactivo para acceso a datos.
 */
public interface StudentRepository extends ReactiveCrudRepository<StudentEntity,String> {
}
