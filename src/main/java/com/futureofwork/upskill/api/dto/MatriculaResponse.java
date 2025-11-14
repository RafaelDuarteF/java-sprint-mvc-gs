package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.StatusMatricula;
import java.time.LocalDate;

public class MatriculaResponse {

    private Long id;
    private Long usuarioId;
    private String usuarioNome;
    private Long trilhaId;
    private String trilhaNome;
    private StatusMatricula status;
    private LocalDate dataInscricao;

    public MatriculaResponse(Long id, Long usuarioId, String usuarioNome, Long trilhaId, String trilhaNome,
                             StatusMatricula status, LocalDate dataInscricao) {
        this.id = id;
        this.usuarioId = usuarioId;
        this.usuarioNome = usuarioNome;
        this.trilhaId = trilhaId;
        this.trilhaNome = trilhaNome;
        this.status = status;
        this.dataInscricao = dataInscricao;
    }

    public Long getId() {
        return id;
    }

    public Long getUsuarioId() {
        return usuarioId;
    }

    public String getUsuarioNome() {
        return usuarioNome;
    }

    public Long getTrilhaId() {
        return trilhaId;
    }

    public String getTrilhaNome() {
        return trilhaNome;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    public LocalDate getDataInscricao() {
        return dataInscricao;
    }
}
