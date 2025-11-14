package com.futureofwork.upskill.domain.service;

import com.futureofwork.upskill.api.dto.CompetenciaResponse;
import com.futureofwork.upskill.api.dto.TrilhaRequest;
import com.futureofwork.upskill.api.dto.TrilhaResponse;
import com.futureofwork.upskill.api.exception.CompetenciaNaoEncontradaException;
import com.futureofwork.upskill.api.exception.RecursoDuplicadoException;
import com.futureofwork.upskill.api.exception.TrilhaNaoEncontradaException;
import com.futureofwork.upskill.domain.model.Competencia;
import com.futureofwork.upskill.domain.model.Trilha;
import com.futureofwork.upskill.domain.repository.CompetenciaRepository;
import com.futureofwork.upskill.domain.repository.TrilhaRepository;
import jakarta.transaction.Transactional;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class TrilhaService {

    private final TrilhaRepository trilhaRepository;
    private final CompetenciaRepository competenciaRepository;

    public TrilhaService(TrilhaRepository trilhaRepository, CompetenciaRepository competenciaRepository) {
        this.trilhaRepository = trilhaRepository;
        this.competenciaRepository = competenciaRepository;
    }

    public List<TrilhaResponse> listar() {
        return trilhaRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public TrilhaResponse buscar(Long id) {
        Trilha trilha = trilhaRepository.findById(id)
                .orElseThrow(() -> new TrilhaNaoEncontradaException(id));
        return toResponse(trilha);
    }

    public TrilhaResponse criar(TrilhaRequest request) {
        if (trilhaRepository.existsByNomeIgnoreCase(request.getNome())) {
            throw new RecursoDuplicadoException("Já existe uma trilha cadastrada com este nome.");
        }
        Trilha trilha = new Trilha(request.getNome(), request.getDescricao(), request.getNivel(),
                request.getCargaHoraria(), request.getFocoPrincipal());
        trilha.setCompetencias(buscarCompetencias(request.getCompetenciaIds()));
        Trilha salva = trilhaRepository.save(trilha);
        return toResponse(salva);
    }

    public TrilhaResponse atualizar(Long id, TrilhaRequest request) {
        Trilha trilha = trilhaRepository.findById(id)
                .orElseThrow(() -> new TrilhaNaoEncontradaException(id));
        if (!trilha.getNome().equalsIgnoreCase(request.getNome())
                && trilhaRepository.existsByNomeIgnoreCase(request.getNome())) {
            throw new RecursoDuplicadoException("Já existe uma trilha cadastrada com este nome.");
        }
        trilha.setNome(request.getNome());
        trilha.setDescricao(request.getDescricao());
        trilha.setNivel(request.getNivel());
        trilha.setCargaHoraria(request.getCargaHoraria());
        trilha.setFocoPrincipal(request.getFocoPrincipal());
        trilha.setCompetencias(buscarCompetencias(request.getCompetenciaIds()));
        return toResponse(trilha);
    }

    public void excluir(Long id) {
        Trilha trilha = trilhaRepository.findById(id)
                .orElseThrow(() -> new TrilhaNaoEncontradaException(id));
        trilhaRepository.delete(trilha);
    }

    private Set<Competencia> buscarCompetencias(List<Long> ids) {
        return ids.stream()
                .map(id -> competenciaRepository.findById(id)
                        .orElseThrow(() -> new CompetenciaNaoEncontradaException(id)))
                .collect(Collectors.toSet());
    }

    private TrilhaResponse toResponse(Trilha trilha) {
        List<CompetenciaResponse> competencias = trilha.getCompetencias().stream()
                .map(competencia -> new CompetenciaResponse(competencia.getId(), competencia.getNome(),
                        competencia.getCategoria(), competencia.getDescricao()))
                .collect(Collectors.toList());
        return new TrilhaResponse(trilha.getId(), trilha.getNome(), trilha.getDescricao(), trilha.getNivel(),
                trilha.getCargaHoraria(), trilha.getFocoPrincipal(), competencias);
    }
}
