package com.levi.forca;

import java.util.Map;

/**
 * Translates the texts shown in the terminal.
 * Every text in the code is written in English; this class
 * returns the Portuguese version when the player picks Portuguese.
 */
public class Textos {

    private static boolean portugues = false;

    // English text -> Portuguese text
    private static final Map<String, String> PT = Map.ofEntries(
        // language and setup
        Map.entry("Invalid option. Type 1 or 2.", "Opção inválida. Digite 1 ou 2."),
        Map.entry("How many players? ", "Quantos jogadores? "),
        Map.entry("Invalid number. Minimum 2 and maximum 6 players.", "Número inválido. Mínimo 2 e máximo 6 jogadores."),
        Map.entry("Invalid input. Please type a number.", "Entrada inválida. Por favor, digite um número."),
        Map.entry("Player name ", "Nome do jogador "),

        // rounds and turns
        Map.entry("ROUND", "RODADA"),
        Map.entry(", type the secret word: ", ", digite a palavra secreta: "),
        Map.entry("Word: ", "Palavra: "),
        Map.entry("  | Mistakes: ", "  | Erros: "),
        Map.entry(", guess a letter or the whole word: ", ", chute uma letra ou a palavra inteira: "),
        Map.entry("Correct!", "Acertou!"),
        Map.entry("Wrong!", "Errou!"),
        Map.entry("Error: ", "Erro: "),
        Map.entry("End of the round! The word was: ", "Fim da rodada! A palavra era: "),
        Map.entry("Press Enter to continue...", "Aperte Enter para continuar..."),

        // end of the game
        Map.entry("GAME OVER", "FIM DE JOGO"),
        Map.entry(" points", " pontos"),
        Map.entry("Winner: ", "Vencedor: "),
        Map.entry("It's a tie between: ", "Empate entre: "),

        // error messages from Sala and JogoForca
        Map.entry("The word can't be chosen in this phase.", "Não é possível escolher a palavra nesta fase."),
        Map.entry("Only the chooser can pick the word.", "Apenas o escolhedor pode escolher a palavra."),
        Map.entry("Letters can't be guessed in this phase.", "Não é possível chutar letras nesta fase."),
        Map.entry("It's not your turn.", "Não é a sua vez."),
        Map.entry("The word can't be guessed in this phase.", "Não é possível chutar a palavra nesta fase."),
        Map.entry("The next round can't start in this phase.", "Não é possível iniciar a próxima rodada nesta fase."),
        Map.entry("Only the room owner can start the next round.", "Apenas o dono da sala pode iniciar a próxima rodada."),
        Map.entry("The room is full! No more players can join.", "Sala cheia! Não é possível adicionar mais jogadores."),
        Map.entry("Players can't join after the game has started.", "Não é possível adicionar jogadores após o início do jogo."),
        Map.entry("You are already in the room.", "Você já está na sala."),
        Map.entry("The game has already started.", "O jogo já foi iniciado."),
        Map.entry("Only the room owner can start the game.", "Apenas o dono da sala pode iniciar o jogo."),

        // messages that end with a value (letter or number): translated by their beginning
        Map.entry("Not enough players to start the game. Minimum: ", "Jogadores insuficientes para iniciar o jogo. Mínimo: "),
        Map.entry("This letter has already been tried: ", "Essa letra já foi tentada: ")
    );

    public static void usarPortugues(boolean valor) {
        portugues = valor;
    }

    public static String t(String ingles) {
        if (!portugues) {
            return ingles;
        }

        // 1) exact match
        String traducao = PT.get(ingles);
        if (traducao != null) {
            return traducao;
        }

        // 2) messages with a value at the end, like "This letter has already been tried: a"
        for (Map.Entry<String, String> par : PT.entrySet()) {
            String inicio = par.getKey();
            if (inicio.endsWith(": ") && ingles.startsWith(inicio)) {
                return par.getValue() + ingles.substring(inicio.length());
            }
        }

        // 3) no translation found: keep the English text
        return ingles;
    }
}
