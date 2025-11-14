package com.futureofwork.upskill.domain.service;

import com.futureofwork.upskill.api.dto.CompetenciaResponse;
import com.futureofwork.upskill.api.exception.CompetenciaNaoEncontradaException;
import com.futureofwork.upskill.domain.model.Competencia;
import com.futureofwork.upskill.domain.repository.CompetenciaRepository;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
public class CompetenciaService {

    private final CompetenciaRepository competenciaRepository;

    public CompetenciaService(CompetenciaRepository competenciaRepository) {
        this.competenciaRepository = competenciaRepository;
    }

    public List<CompetenciaResponse> listar() {
        return competenciaRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public CompetenciaResponse buscar(Long id) {
        Competencia competencia = competenciaRepository.findById(id)
                .orElseThrow(() -> new CompetenciaNaoEncontradaException(id));
        return toResponse(competencia);
    }

    private CompetenciaResponse toResponse(Competencia competencia) {
        return new CompetenciaResponse(competencia.getId(), competencia.getNome(), competencia.getCategoria(),
                competencia.getDescricao());
    }
}
