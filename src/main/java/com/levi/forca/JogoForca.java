package com.levi.forca;

import java.util.HashSet;
import java.util.Set;


public class JogoForca {
    private String palavra;
    private char[] linhas;
    private int erros;
    private Set<Character> letrasTentadas = new HashSet<>();


    private static final int MAX_ERROS = 6;

    public JogoForca(String palavra) {
        this.palavra = palavra.toLowerCase();
        this.linhas = new char[palavra.length()];
        for (int i = 0; i < linhas.length; i++) {
            if (palavra.charAt(i) == ' ') {
                linhas[i] = ' ';
            } else {
                linhas[i] = '_';
            }
            
            
            
        }
        
    }

    public String getLinhas(){
        String texto = "";
        for (int i = 0; i < linhas.length; i++) {
            texto += linhas[i] + " ";
        }
        return texto;
    }

    public String getPalavra() {
        return palavra;
    }

    public boolean tentarLetra (char letra){
        letra = Character.toLowerCase(letra);
        if (letrasTentadas.contains(letra)) {
            throw new IllegalArgumentException("This letter has already been tried: " + letra);
        }
        letrasTentadas.add(letra);
        boolean acertou = false;
        for (int i = 0; i < palavra.length(); i++) {
            if (palavra.charAt(i) == letra) {
                linhas[i] = letra;
                acertou = true;
            }   
        
        }
        if (!acertou) {
            erros++;
        }
        return acertou;
    }

    public boolean chutarPalavra(String chute){
        if (chute.toLowerCase().equals(palavra)){
            linhas = palavra.toCharArray();
            return true;
        }
        erros++;
        return false;
    }

    public int getErros() {
        return erros;
    }

    public boolean perdeu() {
        return erros >= MAX_ERROS;
    }
    
    public boolean ganhou() {
        for (int i = 0; i < linhas.length; i++) {
            if (linhas[i] == '_') {
                return false;
            }
        }
        return true;
    }

}
