package com.levi.forca;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PartidaTerminal {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        Sala sala = new Sala();
        int quantidade = 0;

        // 0. Escolha do idioma
        String idioma = "";
        while (!idioma.equals("1") && !idioma.equals("2")) {
            System.out.print("Type 1 for English / Digite 2 para português: ");
            idioma = entrada.nextLine().trim();
            if (!idioma.equals("1") && !idioma.equals("2")) {
                System.out.println("Invalid option. Type 1 or 2. / Opção inválida. Digite 1 ou 2.");
            }
        }
        Textos.usarPortugues(idioma.equals("2"));

        // 1. Cadastro dos jogadores
        
        while (quantidade < 2 || quantidade > 6){
            System.out.print(Textos.t("How many players? "));
            try {
                quantidade = Integer.parseInt(entrada.nextLine().trim());
                if (quantidade < 2 || quantidade > 6) {
                    System.out.println(Textos.t("Invalid number. Minimum 2 and maximum 6 players."));
                }
            } catch (NumberFormatException e) {
                System.out.println(Textos.t("Invalid input. Please type a number."));
            }
        }
        for (int i = 1; i <= quantidade; i++) {
            System.out.print(Textos.t("Player name ") + i + ": ");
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
            System.out.println("=== " + Textos.t("ROUND") + " " + sala.getRodadaAtual() + " ===");

            String palavra = "";
            while (palavra.isBlank()) {
                System.out.print(escolhedor.getNome() + Textos.t(", type the secret word: "));
                palavra = entrada.nextLine();
            }
            sala.escolherPalavra(escolhedor.getId(), palavra);
            esconderTela();

            // 4. Uma volta deste while = uma jogada
            while (sala.getFase() == FaseSala.JOGO_EM_ANDAMENTO) {
                Jogador vez = sala.getVezDe();
                System.out.println();
                desenharForca(sala.getErros());
                System.out.println(Textos.t("Word: ") + sala.getLinhas() + Textos.t("  | Mistakes: ") + sala.getErros());
                System.out.print(vez.getNome() + Textos.t(", guess a letter or the whole word: "));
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
                    System.out.println(acertou ? Textos.t("Correct!") : Textos.t("Wrong!"));
                } catch (IllegalArgumentException | IllegalStateException e) {
                    System.out.println(Textos.t("Error: ") + Textos.t(e.getMessage()));
                }
            }

            // 5. Fim da rodada
            System.out.println();
            System.out.println(Textos.t("End of the round! The word was: ") + sala.getPalavra());
            mostrarRanking(sala);
            System.out.print(Textos.t("Press Enter to continue..."));
            entrada.nextLine();
            sala.proximaRodada(dono);
        }

        // 6. Fim da partida
        System.out.println();
        System.out.println("=== " + Textos.t("GAME OVER") + " ===");
        mostrarRanking(sala);

        List<Jogador> ranking = sala.getRanking();
        int maiorPontuacao = ranking.get(0).getPontos();

        List<String> vencedores = new ArrayList<>();
        for (Jogador j : ranking) {
            if (j.getPontos() == maiorPontuacao) {
                vencedores.add(j.getNome());
            }
        }

        if (vencedores.size() == 1) {
            System.out.println(Textos.t("Winner: ") + vencedores.get(0) + "!");
        } else {
            System.out.println(Textos.t("It's a tie between: ") + String.join(", ", vencedores) + "!");
        }

        entrada.close();
    }

    private static void mostrarRanking(Sala sala) {
        System.out.println("--- RANKING ---");
        int posicao = 1;
        for (Jogador j : sala.getRanking()) {
            System.out.println(posicao + ". " + j.getNome() + " - " + j.getPontos() + Textos.t(" points"));
            posicao++;
        }
    }

    private static void esconderTela() {
        for (int i = 0; i < 50; i++) {
            System.out.println();
        }
    }

    private static void desenharForca(int erros) {
        String[] desenhos = {
            """
              +---+
              |   |
                  |
                  |
                  |
                  |
            =========
            """,
            """
              +---+
              |   |
              O   |
                  |
                  |
                  |
            =========
            """,
            """
              +---+
              |   |
              O   |
              |   |
                  |
                  |
            =========
            """,
            """
              +---+
              |   |
              O   |
             /|   |
                  |
                  |
            =========
            """,
            """
              +---+
              |   |
              O   |
             /|\\  |
                  |
                  |
            =========
            """,
            """
              +---+
              |   |
              O   |
             /|\\  |
             /    |
                  |
            =========
            """,
            """
              +---+
              |   |
              O   |
             /|\\  |
             / \\  |
                  |
            =========
            """
        };
        System.out.print(desenhos[erros]);
    }
}