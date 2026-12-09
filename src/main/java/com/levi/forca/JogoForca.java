package com.levi.forca;



public class JogoForca {
    private String palavra;
    private char[] linhas;
    
    private int erros;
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
