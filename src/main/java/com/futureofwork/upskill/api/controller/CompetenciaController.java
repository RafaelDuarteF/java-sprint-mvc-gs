package com.futureofwork.upskill.api.controller;

import com.futureofwork.upskill.api.dto.CompetenciaResponse;
import com.futureofwork.upskill.domain.service.CompetenciaService;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/competencias")
public class CompetenciaController {

    private final CompetenciaService competenciaService;

    public CompetenciaController(CompetenciaService competenciaService) {
        this.competenciaService = competenciaService;
    }

    @GetMapping
    public List<CompetenciaResponse> listar() {
        return competenciaService.listar();
    }

    @GetMapping("/{id}")
    public CompetenciaResponse buscar(@PathVariable Long id) {
        return competenciaService.buscar(id);
    }
}
