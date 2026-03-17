
package com.example.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Clase principal de la aplicación.
 *
 * Inicializa Spring Boot y levanta el servidor WebFlux.
 */
@SpringBootApplication
public class StudentApplication {

    /**
     * Punto de entrada de la aplicación.
     */
    public static void main(String[] args) {
        SpringApplication.run(StudentApplication.class, args);
    }
}
