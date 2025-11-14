package com.futureofwork.upskill.api.controller;

import com.futureofwork.upskill.api.dto.TrilhaRequest;
import com.futureofwork.upskill.api.dto.TrilhaResponse;
import com.futureofwork.upskill.api.exception.ErrorResponse;
import com.futureofwork.upskill.domain.service.TrilhaService;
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
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/trilhas")
@Tag(name = "Trilhas", description = "Gestão das trilhas de aprendizagem futuras")
public class TrilhaController {

    private final TrilhaService trilhaService;

    public TrilhaController(TrilhaService trilhaService) {
        this.trilhaService = trilhaService;
    }

        @GetMapping
        @Operation(summary = "Listar trilhas", description = "Retorna todas as trilhas de aprendizagem disponíveis")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de trilhas retornada com sucesso")
        })
    public List<TrilhaResponse> listar() {
        return trilhaService.listar();
    }

    @GetMapping("/{id}")
        @Operation(summary = "Buscar trilha", description = "Recupera uma trilha de aprendizagem pelo identificador")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Trilha encontrada"),
            @ApiResponse(responseCode = "404", description = "Trilha não encontrada",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public TrilhaResponse buscar(@Parameter(description = "Identificador da trilha", example = "1")
                     @PathVariable Long id) {
        return trilhaService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
        @Operation(summary = "Cadastrar trilha", description = "Cria uma nova trilha de aprendizagem com competências associadas")
        @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Trilha criada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Nome de trilha já cadastrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public TrilhaResponse criar(@Valid @RequestBody TrilhaRequest request) {
        return trilhaService.criar(request);
    }

    @PutMapping("/{id}")
        @Operation(summary = "Atualizar trilha", description = "Atualiza informações e competências relacionadas a uma trilha")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Trilha atualizada com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Trilha não encontrada",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "Nome de trilha já cadastrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public TrilhaResponse atualizar(@Parameter(description = "Identificador da trilha", example = "1")
                        @PathVariable Long id,
                        @Valid @RequestBody TrilhaRequest request) {
        return trilhaService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
        @Operation(summary = "Remover trilha", description = "Exclui a trilha de aprendizagem e vínculos associados")
        @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Trilha removida com sucesso"),
            @ApiResponse(responseCode = "404", description = "Trilha não encontrada",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public void excluir(@Parameter(description = "Identificador da trilha", example = "1")
                @PathVariable Long id) {
        trilhaService.excluir(id);
    }
}
