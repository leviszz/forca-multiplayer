package com.levi.forca;

import java.util.List;

public record SalaDTO(
        String codigo,
        FaseSala fase,
        List<String> jogadores,
        String dono
) {
    public static SalaDTO de(String codigo, Sala sala) {
        List<String> nomes = sala.getJogadores().stream()
                .map(Jogador::getNome)
                .toList();
        String dono = sala.getDono() == null ? null : sala.getDono().getNome();
        return new SalaDTO(codigo, sala.getFase(), nomes, dono);
    }
}