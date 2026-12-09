package com.levi.forca;

import java.util.ArrayList;
import java.util.List;

public class Sala {
    private static final int MAX_JOGADORES = 6;
    private List<Jogador> jogadores = new ArrayList<>();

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

        jogadores.add(new Jogador(nomeFinal));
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
}