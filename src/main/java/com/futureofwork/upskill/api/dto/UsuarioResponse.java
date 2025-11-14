package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.Nivel;
import java.time.LocalDate;

public class UsuarioResponse {

    private Long id;
    private String nome;
    private String email;
    private String areaAtuacao;
    private Nivel nivelCarreira;
    private LocalDate dataCadastro;

    public UsuarioResponse(Long id, String nome, String email, String areaAtuacao, Nivel nivelCarreira, LocalDate dataCadastro) {
        this.id = id;
        this.nome = nome;
        this.email = email;
        this.areaAtuacao = areaAtuacao;
        this.nivelCarreira = nivelCarreira;
        this.dataCadastro = dataCadastro;
    }

    public Long getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEmail() {
        return email;
    }

    public String getAreaAtuacao() {
        return areaAtuacao;
    }

    public Nivel getNivelCarreira() {
        return nivelCarreira;
    }

    public LocalDate getDataCadastro() {
        return dataCadastro;
    }
}
