package com.futureofwork.upskill.api.controller;

import com.futureofwork.upskill.api.dto.TrilhaRequest;
import com.futureofwork.upskill.api.dto.TrilhaResponse;
import com.futureofwork.upskill.domain.service.TrilhaService;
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
@RequestMapping("/api/trilhas")
public class TrilhaController {

    private final TrilhaService trilhaService;

    public TrilhaController(TrilhaService trilhaService) {
        this.trilhaService = trilhaService;
    }

    @GetMapping
    public List<TrilhaResponse> listar() {
        return trilhaService.listar();
    }

    @GetMapping("/{id}")
    public TrilhaResponse buscar(@PathVariable Long id) {
        return trilhaService.buscar(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public TrilhaResponse criar(@Valid @RequestBody TrilhaRequest request) {
        return trilhaService.criar(request);
    }

    @PutMapping("/{id}")
    public TrilhaResponse atualizar(@PathVariable Long id, @Valid @RequestBody TrilhaRequest request) {
        return trilhaService.atualizar(id, request);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable Long id) {
        trilhaService.excluir(id);
    }
}
