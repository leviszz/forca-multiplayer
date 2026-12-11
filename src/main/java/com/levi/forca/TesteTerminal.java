package com.levi.forca;
import java.util.Scanner;

public class TesteTerminal {
    public static void main(String[] args) {
        
        JogoForca jogo = new JogoForca("cachorro chupetao");
        Scanner userInput = new Scanner(System.in);
        
        while (!jogo.perdeu() && !jogo.ganhou()) {
            
            
            System.out.println("Palavra: " + jogo.getLinhas());
            System.out.println("Erros: " + jogo.getErros());
            System.out.print("Digite uma letra: ");
            
            
            String tentativa = userInput.nextLine();
            if (tentativa.length() == 1) {
                char letra = tentativa.charAt(0);
                boolean acertou = jogo.tentarLetra(letra);
                if (acertou) {
                    System.out.println("Acertou!");
                } else {
                    System.out.println("Nao tem a letra " + letra);
                }
            } else {
                System.out.println("Digite apenas uma letra!");
            }
            
        }
        if (jogo.ganhou()) {
            System.out.println("Parabens! Voce ganhou!");
        } else {
            System.out.println("Enforcado! A palavra era: " + jogo.getPalavra());
        }

        Sala sala = new Sala();
       
        sala.adicionarJogador("Teste");
        sala.adicionarJogador("Levi");
        sala.adicionarJogador("Levi");
        sala.adicionarJogador("Levi");

        System.out.println("Fase: " + sala.getFase());
        sala.iniciarJogo("Teste");
        System.out.println("Escolhedor: " + sala.getEscolhedor().getNome());
        System.out.println("Fase: " + sala.getFase());

        sala.escolherPalavra("Teste", "banana");
        System.out.println("Vez de: " + sala.getVezDe().getNome());
        System.out.println("Fase: " + sala.getFase());

        System.out.println(sala.getLinhas());

        sala.chutarLetra("Levi", 'a');
        System.out.println(sala.getLinhas());
        System.out.println("Vez de: " + sala.getVezDe().getNome());
        sala.chutarLetra("Levi", 'z');
        System.out.println("Vez de: " + sala.getVezDe().getNome());

        try {
            sala.chutarLetra("Levi 2", 'a');
        } catch (IllegalArgumentException | IllegalStateException e) {
            System.out.println("Erro: " + e.getMessage());
        }

        sala.chutarLetra("Levi 2", 'b');
        sala.chutarLetra("Levi 2", 'n');
        System.out.println(sala.getLinhas());
        System.out.println("Fase: " + sala.getFase());

        sala.proximaRodada("Teste");
        System.out.println("Rodada: " + sala.getRodadaAtual());
        System.out.println("Escolhedor: " + sala.getEscolhedor().getNome());
        System.out.println("Fase: " + sala.getFase());

        sala.escolherPalavra("Levi", "uva");
        System.out.println("Vez de: " + sala.getVezDe().getNome());

        sala.chutarPalavra("Levi 2", "pera");
        System.out.println("Levi 2 errou. Vez de: " + sala.getVezDe().getNome());

        sala.chutarPalavra("Levi 3", "uva");
        System.out.println(sala.getLinhas());
        System.out.println("Fase: " + sala.getFase());

        System.out.println("--- RANKING ---");
        int posicao = 1;
        for (Jogador j : sala.getRanking()) {
            System.out.println(posicao + "º " + j.getNome() + " - " + j.getPontos() + " pontos");
            posicao++;
        }
        


        try {
            sala.iniciarJogo("Levi");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        
        userInput.close();
    }
}
