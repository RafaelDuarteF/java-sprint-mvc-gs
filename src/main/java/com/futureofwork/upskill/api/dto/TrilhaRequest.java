package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.Nivel;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.util.List;

public class TrilhaRequest {

    @NotBlank(message = "O nome da trilha é obrigatório.")
    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres.")
    private String nome;

    @Size(max = 1000, message = "A descrição deve ter no máximo 1000 caracteres.")
    private String descricao;

    @NotNull(message = "O nível da trilha é obrigatório.")
    private Nivel nivel;

    @NotNull(message = "A carga horária é obrigatória.")
    @Min(value = 1, message = "A carga horária deve ser positiva.")
    private Integer cargaHoraria;

    @Size(max = 100, message = "O foco principal deve ter no máximo 100 caracteres.")
    private String focoPrincipal;

    @NotEmpty(message = "Informe pelo menos uma competência relacionada à trilha.")
    private List<Long> competenciaIds;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public void setNivel(Nivel nivel) {
        this.nivel = nivel;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }

    public void setCargaHoraria(Integer cargaHoraria) {
        this.cargaHoraria = cargaHoraria;
    }

    public String getFocoPrincipal() {
        return focoPrincipal;
    }

    public void setFocoPrincipal(String focoPrincipal) {
        this.focoPrincipal = focoPrincipal;
    }

    public List<Long> getCompetenciaIds() {
        return competenciaIds;
    }

    public void setCompetenciaIds(List<Long> competenciaIds) {
        this.competenciaIds = competenciaIds;
    }
}
