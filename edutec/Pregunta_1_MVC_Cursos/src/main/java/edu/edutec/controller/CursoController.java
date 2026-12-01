package edu.edutec.controller;

import edu.edutec.model.Curso;
import edu.edutec.service.CursoService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping
    public String listarCursos(Model model) {
        model.addAttribute("cursos", cursoService.listarTodos());
        return "cursos/lista";
    }

    @GetMapping("/nuevo")
    public String mostrarFormularioRegistro(Model model) {
        model.addAttribute("curso", new Curso());
        return "cursos/formulario";
    }

    @PostMapping("/guardar")
    public String guardarCurso(@Valid @ModelAttribute("curso") Curso curso,
                               BindingResult result,
                               RedirectAttributes flash) {
        if (result.hasErrors()) {
            return "cursos/formulario";
        }
        cursoService.guardar(curso);
        flash.addFlashAttribute("mensaje", "Curso guardado correctamente.");
        return "redirect:/cursos";
    }

    @PostMapping("/{id}/estado")
    public String actualizarEstado(@PathVariable Long id,
                                   @RequestParam("estado") String estado,
                                   RedirectAttributes flash) {
        cursoService.actualizarEstado(id, estado);
        flash.addFlashAttribute("mensaje", "Estado del curso actualizado a " + estado);
        return "redirect:/cursos";
    }

    @PostMapping("/{id}/eliminar")
    public String eliminarCurso(@PathVariable Long id, RedirectAttributes flash) {
        cursoService.eliminar(id);
        flash.addFlashAttribute("mensaje", "Curso eliminado correctamente.");
        return "redirect:/cursos";
    }
}
