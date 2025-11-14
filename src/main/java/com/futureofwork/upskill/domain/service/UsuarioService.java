package com.futureofwork.upskill.domain.service;

import com.futureofwork.upskill.api.dto.UsuarioRequest;
import com.futureofwork.upskill.api.dto.UsuarioResponse;
import com.futureofwork.upskill.api.exception.RecursoDuplicadoException;
import com.futureofwork.upskill.api.exception.UsuarioNaoEncontradoException;
import com.futureofwork.upskill.domain.model.Usuario;
import com.futureofwork.upskill.domain.repository.UsuarioRepository;
import jakarta.transaction.Transactional;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;

@Service
@Transactional
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    public List<UsuarioResponse> listar() {
        return usuarioRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public UsuarioResponse buscar(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
        return toResponse(usuario);
    }

    public UsuarioResponse criar(UsuarioRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RecursoDuplicadoException("Já existe um usuário cadastrado com este e-mail.");
        }
        Usuario usuario = new Usuario(request.getNome(), request.getEmail(), request.getAreaAtuacao(),
                request.getNivelCarreira(), LocalDate.now());
        Usuario salvo = usuarioRepository.save(usuario);
        return toResponse(salvo);
    }

    public UsuarioResponse atualizar(Long id, UsuarioRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
        if (!usuario.getEmail().equalsIgnoreCase(request.getEmail())
                && usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RecursoDuplicadoException("Já existe um usuário cadastrado com este e-mail.");
        }
        usuario.setNome(request.getNome());
        usuario.setEmail(request.getEmail());
        usuario.setAreaAtuacao(request.getAreaAtuacao());
        usuario.setNivelCarreira(request.getNivelCarreira());
        return toResponse(usuario);
    }

    public void excluir(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(id));
        usuarioRepository.delete(usuario);
    }

    private UsuarioResponse toResponse(Usuario usuario) {
        return new UsuarioResponse(usuario.getId(), usuario.getNome(), usuario.getEmail(),
                usuario.getAreaAtuacao(), usuario.getNivelCarreira(), usuario.getDataCadastro());
    }
}
