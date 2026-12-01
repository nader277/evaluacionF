package edu.edutec.controller;

import edu.edutec.model.Curso;
import edu.edutec.repository.CursoJpaRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/jpa/cursos")
public class CursoJpaController {

    private final CursoJpaRepository cursoJpaRepository;

    public CursoJpaController(CursoJpaRepository cursoJpaRepository) {
        this.cursoJpaRepository = cursoJpaRepository;
    }

    @GetMapping
    public String verCursosYFormulario(Model model) {
        model.addAttribute("listaCursos", cursoJpaRepository.findAllByOrderByIdDesc());
        model.addAttribute("nuevoCurso", new Curso());
        return "cursos-jpa";
    }

    @PostMapping("/registrar")
    public String registrarCurso(@ModelAttribute("nuevoCurso") Curso curso) {
        cursoJpaRepository.save(curso);
        return "redirect:/jpa/cursos";
    }
}
