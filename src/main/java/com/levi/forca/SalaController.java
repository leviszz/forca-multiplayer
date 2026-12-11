package com.levi.forca;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@RestController
@RequestMapping("/api/salas")
public class SalaController {
    private final SalaService salaService;

    public SalaController(SalaService salaService) {
        this.salaService = salaService;
    }

    @PostMapping
    public String criarSala(){
        return salaService.criarSala();
    }

    @GetMapping("/{codigo}")
    public SalaDTO verSala(@PathVariable String codigo) {
        Sala sala = salaService.buscarSala(codigo);
        return SalaDTO.de(codigo.toUpperCase(), sala);
    } 


    
}
