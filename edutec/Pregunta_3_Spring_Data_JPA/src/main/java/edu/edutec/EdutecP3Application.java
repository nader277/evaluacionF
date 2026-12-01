package edu.edutec;

import edu.edutec.model.Curso;
import edu.edutec.repository.CursoJpaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class EdutecP3Application {
    public static void main(String[] args) {
        SpringApplication.run(EdutecP3Application.class, args);
    }

    @Bean
    CommandLineRunner cargarDatosIniciales(CursoJpaRepository repo) {
        return args -> {
            repo.save(new Curso("Base de Datos Relacionales", 4, "VIGENTE"));
            repo.save(new Curso("Programación Orientada a Objetos", 5, "VIGENTE"));
            repo.save(new Curso("Inteligencia Artificial", 4, "PROYECTADO"));
        };
    }
}
