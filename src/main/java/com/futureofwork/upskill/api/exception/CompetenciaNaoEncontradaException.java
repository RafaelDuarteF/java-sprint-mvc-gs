package com.futureofwork.upskill.api.exception;

public class CompetenciaNaoEncontradaException extends RuntimeException {

    public CompetenciaNaoEncontradaException(Long id) {
        super("Competência com id " + id + " não foi encontrada.");
    }
}
