package com.futureofwork.upskill.api.controller;

import com.futureofwork.upskill.api.dto.UsuarioRequest;
import com.futureofwork.upskill.api.dto.UsuarioResponse;
import com.futureofwork.upskill.api.exception.ErrorResponse;
import com.futureofwork.upskill.domain.service.UsuarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import java.util.List;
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
@RequestMapping("/api/usuarios")
@Tag(name = "Usuários", description = "Gestão de profissionais que buscam upskilling e reskilling")
public class UsuarioController {

    private final UsuarioService usuarioService;

    public UsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

        @GetMapping
        @Operation(summary = "Listar usuários", description = "Retorna todos os profissionais cadastrados na plataforma")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Lista de usuários retornada com sucesso")
        })
    public List<UsuarioResponse> listar() {
        return usuarioService.listar();
    }

    @GetMapping("/{id}")
        @Operation(summary = "Buscar usuário", description = "Recupera um profissional pelo identificador único")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário encontrado"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public UsuarioResponse buscar(@Parameter(description = "Identificador do usuário", example = "1")
                      @PathVariable Long id) {
        return usuarioService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
        @Operation(summary = "Cadastrar usuário", description = "Cria um novo profissional na plataforma")
        @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Usuário criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "E-mail já cadastrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public UsuarioResponse criar(@Valid @RequestBody UsuarioRequest request) {
        return usuarioService.criar(request);
    }

    @PutMapping("/{id}")
        @Operation(summary = "Atualizar usuário", description = "Atualiza dados cadastrais de um profissional")
        @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Usuário atualizado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class))),
            @ApiResponse(responseCode = "422", description = "E-mail já cadastrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public UsuarioResponse atualizar(@Parameter(description = "Identificador do usuário", example = "1")
                         @PathVariable Long id,
                         @Valid @RequestBody UsuarioRequest request) {
        return usuarioService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
        @Operation(summary = "Remover usuário", description = "Exclui um profissional e suas matrículas associadas")
        @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Usuário removido com sucesso"),
            @ApiResponse(responseCode = "404", description = "Usuário não encontrado",
                content = @Content(schema = @Schema(implementation = ErrorResponse.class)))
        })
        public void excluir(@Parameter(description = "Identificador do usuário", example = "1")
                @PathVariable Long id) {
        usuarioService.excluir(id);
    }
}
