package com.futureofwork.upskill.domain.service;

import com.futureofwork.upskill.api.dto.MatriculaRequest;
import com.futureofwork.upskill.api.dto.MatriculaResponse;
import com.futureofwork.upskill.api.exception.MatriculaNaoEncontradaException;
import com.futureofwork.upskill.api.exception.TrilhaNaoEncontradaException;
import com.futureofwork.upskill.api.exception.UsuarioNaoEncontradoException;
import com.futureofwork.upskill.domain.model.Matricula;
import com.futureofwork.upskill.domain.model.StatusMatricula;
import com.futureofwork.upskill.domain.model.Trilha;
import com.futureofwork.upskill.domain.model.Usuario;
import com.futureofwork.upskill.domain.repository.MatriculaRepository;
import com.futureofwork.upskill.domain.repository.TrilhaRepository;
import com.futureofwork.upskill.domain.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class MatriculaService {

    private final MatriculaRepository matriculaRepository;
    private final UsuarioRepository usuarioRepository;
    private final TrilhaRepository trilhaRepository;

    public MatriculaService(MatriculaRepository matriculaRepository, UsuarioRepository usuarioRepository,
                            TrilhaRepository trilhaRepository) {
        this.matriculaRepository = matriculaRepository;
        this.usuarioRepository = usuarioRepository;
        this.trilhaRepository = trilhaRepository;
    }

    public List<MatriculaResponse> listar() {
        return matriculaRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public MatriculaResponse buscar(Long id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new MatriculaNaoEncontradaException(id));
        return toResponse(matricula);
    }

    public MatriculaResponse criar(MatriculaRequest request) {
        Usuario usuario = usuarioRepository.findById(request.getUsuarioId())
                .orElseThrow(() -> new UsuarioNaoEncontradoException(request.getUsuarioId()));
        Trilha trilha = trilhaRepository.findById(request.getTrilhaId())
                .orElseThrow(() -> new TrilhaNaoEncontradaException(request.getTrilhaId()));
        LocalDate dataInscricao = request.getDataInscricao() != null ? request.getDataInscricao() : LocalDate.now();
        Matricula matricula = new Matricula(usuario, trilha, dataInscricao, request.getStatus());
        Matricula salva = matriculaRepository.save(matricula);
        return toResponse(salva);
    }

    public MatriculaResponse atualizarStatus(Long id, StatusMatricula status) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new MatriculaNaoEncontradaException(id));
        matricula.setStatus(status);
        return toResponse(matricula);
    }

    public void excluir(Long id) {
        Matricula matricula = matriculaRepository.findById(id)
                .orElseThrow(() -> new MatriculaNaoEncontradaException(id));
        matriculaRepository.delete(matricula);
    }

    private MatriculaResponse toResponse(Matricula matricula) {
        return new MatriculaResponse(matricula.getId(), matricula.getUsuario().getId(),
                matricula.getUsuario().getNome(), matricula.getTrilha().getId(),
                matricula.getTrilha().getNome(), matricula.getStatus(), matricula.getDataInscricao());
    }
}
