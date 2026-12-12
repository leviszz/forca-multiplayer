package com.levi.forca;

public class Jogador {
    private final String nome;
    private final String id;
    private int pontos;

    public Jogador(String id, String nome) {
        this.nome = nome;
        this.id = id;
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

    public String getId(){
        return id;
    }

    
}
