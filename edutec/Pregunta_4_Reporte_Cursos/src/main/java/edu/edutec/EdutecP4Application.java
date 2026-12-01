package edu.edutec;

import edu.edutec.model.Curso;
import edu.edutec.repository.CursoReporteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EdutecP4Application {
    public static void main(String[] args) {
        SpringApplication.run(EdutecP4Application.class, args);
    }

    @Bean
    CommandLineRunner seedData(CursoReporteRepository repo) {
        return args -> {
            repo.save(new Curso("Algoritmos y Estructuras de Datos", 4, "VIGENTE"));
            repo.save(new Curso("Desarrollo Web con Spring Boot", 5, "VIGENTE"));
            repo.save(new Curso("Base de Datos II", 4, "VIGENTE"));
            repo.save(new Curso("Arquitectura de Software", 4, "PROYECTADO"));
            repo.save(new Curso("Seguridad Informática", 3, "PROYECTADO"));
            repo.save(new Curso("Sistemas Operativos I", 4, "CERRADO"));
        };
    }
}
