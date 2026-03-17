
package com.example.student.infrastructure.adapter;

import com.example.student.application.port.StudentRepositoryPort;
import com.example.student.domain.model.Student;
import com.example.student.infrastructure.entity.StudentEntity;
import com.example.student.infrastructure.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

/**
 * Adaptador que conecta el repositorio R2DBC
 * con el puerto del dominio.
 */
@Component
@RequiredArgsConstructor
public class StudentRepositoryAdapter implements StudentRepositoryPort {

    private final StudentRepository repository;

    private Student toDomain(StudentEntity e){
        return new Student(e.getId(),e.getName(),e.getEmail(),e.getAge());
    }

    private StudentEntity toEntity(Student s){
        return new StudentEntity(s.getId(),s.getName(),s.getEmail(),s.getAge());
    }

    public Mono<Student> save(Student s){
        return repository.save(toEntity(s)).map(this::toDomain);
    }

    public Flux<Student> findAll(){
        return repository.findAll().map(this::toDomain);
    }

    public Mono<Student> findById(String id){
        return repository.findById(id).map(this::toDomain);
    }

    public Mono<Void> delete(String id){
        return repository.deleteById(id);
    }
}
