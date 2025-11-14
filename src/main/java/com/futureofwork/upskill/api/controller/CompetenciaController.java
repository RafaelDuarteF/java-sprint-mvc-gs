package com.futureofwork.upskill.api.controller;

import com.futureofwork.upskill.api.dto.CompetenciaResponse;
import com.futureofwork.upskill.api.exception.ErrorResponse;
import com.futureofwork.upskill.domain.service.CompetenciaService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/competencias")
@Tag(name = "Competências", description = "Catálogo de competências do futuro do trabalho")
public class CompetenciaController {

    private final CompetenciaService competenciaService;

    public CompetenciaController(CompetenciaService competenciaService) {
        this.competenciaService = competenciaService;
    }

    @GetMapping
    @Operation(summary = "Listar competências", description = "Retorna o catálogo de competências priorizadas")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de competências retornada com sucesso")
    })
    public List<CompetenciaResponse> listar() {
        return competenciaService.listar();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Detalhar competência", description = "Recupera informações de uma competência específica")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Competência encontrada"),
            @ApiResponse(responseCode = "404", description = "Competência não encontrada",
                    content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
    })
    public CompetenciaResponse buscar(@Parameter(description = "Identificador da competência", example = "1")
                                      @PathVariable Long id) {
        return competenciaService.buscar(id);
    }
}
