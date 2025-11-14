package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.StatusMatricula;
import jakarta.validation.constraints.NotNull;

public class MatriculaStatusRequest {

    @NotNull(message = "O status da matrícula é obrigatório.")
    private StatusMatricula status;

    public StatusMatricula getStatus() {
        return status;
    }

    public void setStatus(StatusMatricula status) {
        this.status = status;
    }
}
