package com.levi.forca;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class OlaController {
    @GetMapping("/api/ola")
    public String ola() {
        return "Olá, mundo!";
    }

    @GetMapping("/api/jogador-teste")
    public Jogador jogadorTeste(){
        Jogador jogador = new Jogador("Levi");
        jogador.adicionarPonto(50);
        return jogador;
    }

}
