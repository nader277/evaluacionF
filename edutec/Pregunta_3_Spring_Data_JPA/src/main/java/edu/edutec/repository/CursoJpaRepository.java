package edu.edutec.repository;

import edu.edutec.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CursoJpaRepository extends JpaRepository<Curso, Long> {
    List<Curso> findAllByOrderByIdDesc();
}
