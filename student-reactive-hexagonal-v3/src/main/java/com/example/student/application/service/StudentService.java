
package com.example.student.application.service;

import com.example.student.application.port.StudentRepositoryPort;
import com.example.student.domain.model.Student;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Caso de uso del sistema encargado de gestionar estudiantes.
 *
 * Contiene la lógica del negocio del CRUD.
 */
@Service
@RequiredArgsConstructor
public class StudentService {

    /**
     * Puerto de persistencia.
     */
    private final StudentRepositoryPort repository;

    /**
     * Crear estudiante.
     */
    public Mono<Student> create(Student student){
        return repository.save(student);
    }

    /**
     * Listar todos los estudiantes.
     */
    public Flux<Student> findAll(){
        return repository.findAll();
    }

    /**
     * Buscar estudiante por ID.
     */
    public Mono<Student> findById(String id){
        return repository.findById(id);
    }

    /**
     * Actualizar estudiante.
     */
    public Mono<Student> update(Student student){
        return repository.save(student);
    }

    /**
     * Eliminar estudiante.
     */
    public Mono<Void> delete(String id){
        return repository.delete(id);
    }
}
