
package com.example.student.application.port;

import com.example.student.domain.model.Student;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Puerto de salida que define operaciones
 * de persistencia para estudiantes.
 */
public interface StudentRepositoryPort {

    Mono<Student> save(Student student);

    Flux<Student> findAll();

    Mono<Student> findById(String id);

    Mono<Void> delete(String id);

}
