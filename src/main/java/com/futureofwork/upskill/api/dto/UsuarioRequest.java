package com.futureofwork.upskill.api.dto;

import com.futureofwork.upskill.domain.model.Nivel;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class UsuarioRequest {

    @NotBlank(message = "O nome é obrigatório.")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres.")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório.")
    @Email(message = "Informe um e-mail válido.")
    @Size(max = 150, message = "O e-mail deve ter no máximo 150 caracteres.")
    private String email;

    @Size(max = 100, message = "A área de atuação deve ter no máximo 100 caracteres.")
    private String areaAtuacao;

    @NotNull(message = "O nível de carreira é obrigatório.")
    private Nivel nivelCarreira;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAreaAtuacao() {
        return areaAtuacao;
    }

    public void setAreaAtuacao(String areaAtuacao) {
        this.areaAtuacao = areaAtuacao;
    }

    public Nivel getNivelCarreira() {
        return nivelCarreira;
    }

    public void setNivelCarreira(Nivel nivelCarreira) {
        this.nivelCarreira = nivelCarreira;
    }
}
