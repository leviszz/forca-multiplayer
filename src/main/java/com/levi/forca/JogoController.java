package com.levi.forca;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;

@Controller
public class JogoController {
    private final SalaService salaService;

    public JogoController(SalaService salaService) {
        this.salaService = salaService;
    }

    @MessageMapping("/salas/{codigo}/entrar")
    @SendTo("/topic/salas/{codigo}")
    public SalaDTO entrar(@DestinationVariable String codigo, EntrarRequest pedido) {
        Sala sala = salaService.buscarSala(codigo);
        synchronized (sala) {
            sala.adicionarJogador(pedido.nome());
            return SalaDTO.de(codigo, sala);
        }
    }
}