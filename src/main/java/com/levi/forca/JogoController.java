package com.levi.forca;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

@Controller
public class JogoController {
    private final SalaService salaService;
    private final SimpMessagingTemplate mensageiro;

    public JogoController(SalaService salaService, SimpMessagingTemplate mensageiro) {
        this.salaService = salaService;
        this.mensageiro = mensageiro;
    }

    @MessageMapping("/salas/{codigo}/entrar")
    public void entrar(@DestinationVariable String codigo, EntrarRequest pedido) {
        try {
            Sala sala = salaService.buscarSala(codigo);
            SalaDTO estado;
            synchronized (sala) {
                sala.adicionarJogador(pedido.id(), pedido.nome());
                estado = SalaDTO.de(codigo.toUpperCase(), sala);
            }
            mensageiro.convertAndSend("/topic/salas/" + codigo.toUpperCase(), estado);
        } catch (SalaNaoEncontradaException | IllegalArgumentException | IllegalStateException e) {
            mensageiro.convertAndSend("/topic/erros/" + pedido.id(), e.getMessage());
        }
    }
}