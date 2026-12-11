package com.levi.forca;

public class SalaNaoEncontradaException extends RuntimeException {
    public SalaNaoEncontradaException(String codigo) {
        super("Sala " + codigo + " não encontrada.");
    }
}