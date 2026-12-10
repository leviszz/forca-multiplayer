package com.levi.forca;

public class Jogador {
    private final String nome;
    private int pontos;

    public Jogador(String nome) {
        this.nome = nome;
        this.pontos = 0;
    }



    public String getNome() {
        return nome;
    }

    public int getPontos() {
        return pontos;
    }

    public void adicionarPonto(int quantidade) {
        pontos += quantidade;
    }

    
}
