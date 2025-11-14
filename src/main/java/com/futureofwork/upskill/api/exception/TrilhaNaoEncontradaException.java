package com.futureofwork.upskill.api.exception;

public class TrilhaNaoEncontradaException extends RuntimeException {

    public TrilhaNaoEncontradaException(Long id) {
        super("Trilha com id " + id + " não foi encontrada.");
    }
}
