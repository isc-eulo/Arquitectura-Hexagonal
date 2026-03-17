
package com.example.student.infrastructure.rest;

import com.example.student.application.service.StudentService;
import com.example.student.domain.model.Student;
import com.example.student.infrastructure.rest.dto.StudentRequest;
import com.example.student.infrastructure.rest.dto.StudentResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.UUID;

/**
 * Controlador REST que expone el CRUD de estudiantes.
 */
@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
@Tag(name="Students API", description="Operaciones CRUD para estudiantes")
public class StudentController {

    private final StudentService service;

    @Operation(summary="Listar estudiantes")
    @GetMapping
    public Flux<StudentResponse> list(){
        return service.findAll()
                .map(s -> new StudentResponse(s.getId(),s.getName(),s.getEmail(),s.getAge()));
    }

    @Operation(summary="Buscar estudiante por ID")
    @GetMapping("/{id}")
    public Mono<StudentResponse> get(@PathVariable String id){
        return service.findById(id)
                .map(s -> new StudentResponse(s.getId(),s.getName(),s.getEmail(),s.getAge()));
    }

    @Operation(summary="Crear estudiante")
    @PostMapping
    public Mono<StudentResponse> create(@RequestBody StudentRequest request){

        Student student = new Student(
                UUID.randomUUID().toString(),
                request.getName(),
                request.getEmail(),
                request.getAge()
        );

        return service.create(student)
                .map(s -> new StudentResponse(s.getId(),s.getName(),s.getEmail(),s.getAge()));
    }

    @Operation(summary="Actualizar estudiante")
    @PutMapping("/{id}")
    public Mono<StudentResponse> update(@PathVariable String id,
                                        @RequestBody StudentRequest request){

        Student student = new Student(
                id,
                request.getName(),
                request.getEmail(),
                request.getAge()
        );

        return service.update(student)
                .map(s -> new StudentResponse(s.getId(),s.getName(),s.getEmail(),s.getAge()));
    }

    @Operation(summary="Eliminar estudiante")
    @DeleteMapping("/{id}")
    public Mono<Void> delete(@PathVariable String id){
        return service.delete(id);
    }
}
