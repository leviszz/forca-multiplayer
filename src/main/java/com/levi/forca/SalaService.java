package com.levi.forca;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class SalaService {
    private static final String LETRAS = "ABCDEFGHIJKLMNOPQRSTUVWXYZ23456789";
    private static final int TAMANHO_CODIGO = 5;
    private final Map<String, Sala> salas = new ConcurrentHashMap<>();
    private final Random random = new Random();

    public String criarSala() {
        String codigo;
        do{
            codigo = gerarCodigo();
        } while (salas.containsKey(codigo));

        salas.put(codigo, new Sala());
        return codigo;
    }

    public Sala buscarSala(String codigo) {
        Sala sala = salas.get(codigo.toUpperCase());
        if (sala == null) {
            throw new SalaNaoEncontradaException(codigo);
        }
        return sala;
    }

    private String gerarCodigo(){
        String codigo = "";
        for (int i=0; i < TAMANHO_CODIGO; i++) {
            codigo += LETRAS.charAt(random.nextInt(LETRAS.length()));
        }
        return codigo;
    }


    
}
