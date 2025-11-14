package com.futureofwork.upskill.api.exception;

public class MatriculaNaoEncontradaException extends RuntimeException {

    public MatriculaNaoEncontradaException(Long id) {
        super("Matrícula com id " + id + " não foi encontrada.");
    }
}
