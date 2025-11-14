package com.futureofwork.upskill.api.dto;

public class CompetenciaResponse {

    private Long id;
    private String nome;
    private String categoria;
    private String descricao;

    public CompetenciaResponse(Long id, String nome, String categoria, String descricao) {
        this.id = id;
        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }
}
