package edu.edutec.controller;

import edu.edutec.repository.CursoReporteRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/reportes")
public class ReporteController {

    private final CursoReporteRepository repository;

    public ReporteController(CursoReporteRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/cursos")
    public String generarReporteCursos(Model model) {
        long vigentes = repository.countByEstado("VIGENTE");
        long cerrados = repository.countByEstado("CERRADO");
        long proyectados = repository.countByEstado("PROYECTADO");
        long total = repository.count();

        double pctVigentes = total > 0 ? (vigentes * 100.0) / total : 0;
        double pctCerrados = total > 0 ? (cerrados * 100.0) / total : 0;
        double pctProyectados = total > 0 ? (proyectados * 100.0) / total : 0;

        model.addAttribute("vigentes", vigentes);
        model.addAttribute("cerrados", cerrados);
        model.addAttribute("proyectados", proyectados);
        model.addAttribute("total", total);

        model.addAttribute("pctVigentes", String.format("%.1f", pctVigentes));
        model.addAttribute("pctCerrados", String.format("%.1f", pctCerrados));
        model.addAttribute("pctProyectados", String.format("%.1f", pctProyectados));
        model.addAttribute("cursos", repository.findAll());

        return "reporte-cursos";
    }
}
