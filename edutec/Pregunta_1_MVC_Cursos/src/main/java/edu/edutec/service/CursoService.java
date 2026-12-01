package edu.edutec.service;

import edu.edutec.model.Curso;
import java.util.List;
import java.util.Optional;

public interface CursoService {
    List<Curso> listarTodos();
    Optional<Curso> buscarPorId(Long id);
    Curso guardar(Curso curso);
    void actualizarEstado(Long id, String nuevoEstado);
    void eliminar(Long id);
}
