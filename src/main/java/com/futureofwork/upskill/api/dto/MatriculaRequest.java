package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.StatusMatricula;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class MatriculaRequest {

    @NotNull(message = "O identificador do usuário é obrigatório.")
    private Long usuarioId;

    @NotNull(message = "O identificador da trilha é obrigatório.")
    private Long trilhaId;

    @NotNull(message = "O status da matrícula é obrigatório.")
    private StatusMatricula status;

    private LocalDate dataInscricao;

    public Long getUsuarioId() {
        return usuarioId;
    }

    public void setUsuarioId(Long usuarioId) {
        this.usuarioId = usuarioId;
    }

    public Long getTrilhaId() {
        return trilhaId;
    }

    public void setTrilhaId(Long trilhaId) {
        this.trilhaId = trilhaId;
    }

    public StatusMatricula getStatus() {
        return status;
    }

    public void setStatus(StatusMatricula status) {
        this.status = status;
    }

    public LocalDate getDataInscricao() {
        return dataInscricao;
    }

    public void setDataInscricao(LocalDate dataInscricao) {
        this.dataInscricao = dataInscricao;
    }
}
