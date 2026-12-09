package com.levi.forca;
import java.util.ArrayList;
import java.util.List;


public class Sala {
    private List<Jogador> jogadores = new ArrayList<>();

    public void adicionarJogador(String nome) {
        jogadores.add(new Jogador(nome));
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }
    
}
