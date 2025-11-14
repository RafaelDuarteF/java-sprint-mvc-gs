package com.futureofwork.upskill.api.controller;

import com.futureofwork.upskill.api.dto.MatriculaRequest;
import com.futureofwork.upskill.api.dto.MatriculaResponse;
import com.futureofwork.upskill.api.dto.MatriculaStatusRequest;
import com.futureofwork.upskill.api.exception.ErrorResponse;
import com.futureofwork.upskill.domain.service.MatriculaService;
import jakarta.validation.Valid;
import java.util.List;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/matriculas")
@Tag(name = "Matrículas", description = "Gerenciamento das inscrições dos profissionais nas trilhas")
public class MatriculaController {

    private final MatriculaService matriculaService;

    public MatriculaController(MatriculaService matriculaService) {
        this.matriculaService = matriculaService;
    }

        @GetMapping
        @Operation(summary = "Listar matrículas", description = "Retorna todas as matrículas e status associados")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de matrículas retornada com sucesso")
        })
    public List<MatriculaResponse> listar() {
        return matriculaService.listar();
    }

    @GetMapping("/{id}")
        @Operation(summary = "Buscar matrícula", description = "Recupera uma matrícula pelo identificador")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Matrícula encontrada"),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public MatriculaResponse buscar(@Parameter(description = "Identificador da matrícula", example = "1")
                        @PathVariable Long id) {
        return matriculaService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
        @Operation(summary = "Criar matrícula", description = "Inscreve um profissional em uma trilha de aprendizagem")
        @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Matrícula criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Usuário ou trilha não encontrados",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public MatriculaResponse criar(@Valid @RequestBody MatriculaRequest request) {
        return matriculaService.criar(request);
    }

    @PatchMapping("/{id}/status")
        @Operation(summary = "Atualizar status da matrícula", description = "Atualiza o status de uma matrícula existente")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Status atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Status inválido",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public MatriculaResponse atualizarStatus(@Parameter(description = "Identificador da matrícula", example = "1")
                             @PathVariable Long id,
                             @Valid @RequestBody MatriculaStatusRequest request) {
        return matriculaService.atualizarStatus(id, request.getStatus());
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
        @Operation(summary = "Remover matrícula", description = "Exclui uma matrícula da plataforma")
        @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Matrícula removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Matrícula não encontrada",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public void excluir(@Parameter(description = "Identificador da matrícula", example = "1")
                @PathVariable Long id) {
        matriculaService.excluir(id);
    }
}
