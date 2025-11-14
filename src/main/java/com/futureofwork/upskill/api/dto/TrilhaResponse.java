package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.Nivel;
import java.util.List;

public class TrilhaResponse {

    private Long id;
    private String nome;
    private String descricao;
    private Nivel nivel;
    private Integer cargaHoraria;
    private String focoPrincipal;
    private List<CompetenciaResponse> competencias;

    public TrilhaResponse(Long id, String nome, String descricao, Nivel nivel, Integer cargaHoraria,
                          String focoPrincipal, List<CompetenciaResponse> competencias) {
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.nivel = nivel;
        this.cargaHoraria = cargaHoraria;
        this.focoPrincipal = focoPrincipal;
        this.competencias = competencias;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public Nivel getNivel() {
        return nivel;
    }

    public Integer getCargaHoraria() {
        return cargaHoraria;
    }

    public String getFocoPrincipal() {
        return focoPrincipal;
    }

    public List<CompetenciaResponse> getCompetencias() {
        return competencias;
    }
}
