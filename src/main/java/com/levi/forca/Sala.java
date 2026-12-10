package com.levi.forca;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private static final int MAX_JOGADORES = 6;
    private static final int MIN_JOGADORES = 2;
    private List<Jogador> jogadores = new ArrayList<>();
    private Jogador dono;

    public void adicionarJogador(String nome) {
        if (jogadores.size() >= MAX_JOGADORES) {
            throw new IllegalStateException("Sala cheia! Não é possível adicionar mais jogadores.");
        }

        String nomeFinal = nome;
        int numero = 2;
        while (nomeExiste(nomeFinal)) {
            nomeFinal = nome + " " + numero;
            numero++;
        }

        Jogador novo = new Jogador (nomeFinal);
        jogadores.add(novo);
        if (dono == null) {
            dono = novo;
        }

    }

    public Jogador getDono(){
        return dono;
    }
    public List<Jogador> getJogadores() {
        return jogadores;
    }

    private boolean nomeExiste(String nome) {
        for (Jogador jogador : jogadores) {
            if (jogador.getNome().equals(nome)) {
                return true;
            }
        }
        return false;
    }

    public void iniciarJogo(String nome) {
        if (jogadores.size() < MIN_JOGADORES) {
            throw new IllegalStateException("É necessário pelo menos " + MIN_JOGADORES + " jogadores para iniciar o jogo.");
        }
        if (!nome.equals(dono.getNome())) {
            throw new IllegalArgumentException("Apenas o dono da sala pode iniciar o jogo.");
        } 
    }

    
}