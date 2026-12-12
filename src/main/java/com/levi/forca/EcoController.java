package com.levi.forca;

import org.springframework.messaging.handler.annotation.DestinationVariable;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.SendTo;
import org.springframework.stereotype.Controller;


@Controller
public class EcoController {
    @MessageMapping("/salas/{codigo}/eco")
    @SendTo("/topic/salas/{codigo}")
    public String eco(@DestinationVariable String codigo, String mensagem) {
        return "["+ codigo + "]" +mensagem;
    }

    
}
