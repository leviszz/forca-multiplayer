package com.levi.forca;

import java.util.Scanner;

public class PartidaTerminal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Sala sala = new Sala();
        int quantidade = 0;

        // 1. Cadastro dos jogadores
        
        while (quantidade < 2 || quantidade > 6){
            System.out.print("Quantos jogadores? ");
            try {
                quantidade = Integer.parseInt(entrada.nextLine().trim());
                if (quantidade < 2 || quantidade > 6) {
                    System.out.println("Número inválido. Minimo 2 e máximo 6 jogadores.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Por favor, digite um número.");
            }
        }
        for (int i = 1; i <= quantidade; i++) {
            System.out.print("Nome do jogador " + i + ": ");
            String nome = entrada.nextLine();
            sala.adicionarJogador("jogador" + i, nome);

        }

        // 2. O dono inicia a partida
        String dono = sala.getDono().getId();
        sala.iniciarJogo(dono);

        // 3. Uma volta deste while = uma rodada
        while (sala.getFase() != FaseSala.JOGO_FINALIZADO) {
            Jogador escolhedor = sala.getEscolhedor();
            System.out.println();
            System.out.println("=== RODADA " + sala.getRodadaAtual() + " ===");

            String palavra = "";
            while (palavra.isBlank()) {
                System.out.print(escolhedor.getNome() + ", digite a palavra secreta: ");
                palavra = entrada.nextLine();
            }
            sala.escolherPalavra(escolhedor.getId(), palavra);
            esconderTela();

            // 4. Uma volta deste while = uma jogada
            while (sala.getFase() == FaseSala.JOGO_EM_ANDAMENTO) {
                Jogador vez = sala.getVezDe();
                System.out.println();
                System.out.println("Palavra: " + sala.getLinhas() + "  | Erros: " + sala.getErros());
                System.out.print(vez.getNome() + ", chute uma letra ou a palavra inteira: ");
                String chute = entrada.nextLine();

                if (chute.isBlank()) {
                    continue;
                }

                try {
                    boolean acertou;
                    if (chute.length() == 1) {
                        acertou = sala.chutarLetra(vez.getId(), chute.charAt(0));
                    } else {
                        acertou = sala.chutarPalavra(vez.getId(), chute);
                    }
                    System.out.println(acertou ? "Acertou!" : "Errou!");
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println("Erro: " + e.getMessage());
                }
            }

            // 5. Fim da rodada
            System.out.println();
            System.out.println("Fim da rodada! A palavra era: " + sala.getPalavra());
            mostrarRanking(sala);
            System.out.print("Aperte Enter para continuar...");
            entrada.nextLine();
            sala.proximaRodada(dono);
        }

        // 6. Fim da partida
        System.out.println();
        System.out.println("=== FIM DE JOGO ===");
        mostrarRanking(sala);
        System.out.println("Vencedor: " + sala.getRanking().get(0).getNome() + "!");

        entrada.close();
    }

    private static void mostrarRanking(Sala sala) {
        System.out.println("--- RANKING ---");
        int posicao = 1;
        for (Jogador j : sala.getRanking()) {
            System.out.println(posicao + "º " + j.getNome() + " - " + j.getPontos() + " pontos");
            posicao++;
        }
    }

    private static void esconderTela() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }
}