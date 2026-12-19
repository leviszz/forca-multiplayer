package com.levi.forca;
import java.util.Comparator;
import java.util.ArrayList;
import java.util.List;

public class Sala {
    private static final int MAX_JOGADORES = 6;
    private static final int MIN_JOGADORES = 2;
    private static final int PONTOS_POR_LETRA = 10;
    private static final int PONTOS_POR_VITORIA = 30;
    private static final int BONUS_ESCOLHEDOR = 50;
    private static final int BONUS_CHUTE_PALAVRA = 20;
    private List<Jogador> jogadores = new ArrayList<>();
    private Jogador dono;
    private FaseSala fase = FaseSala.AGUARDANDO_JOGADORES;
    private int rodadaAtual;
    private Jogador escolhedor;
    private JogoForca jogo;
    private Jogador vezDe;

    public void escolherPalavra(String id, String palavra) {
        if (fase != FaseSala.ESCOLHENDO_PALAVRA) {
            throw new IllegalStateException("The word can't be chosen in this phase.");
        }
        if (!id.equals(escolhedor.getId())) {
            throw new IllegalArgumentException("Only the chooser can pick the word.");
        }
        jogo = new JogoForca(palavra);
        fase = FaseSala.JOGO_EM_ANDAMENTO;
        vezDe = escolhedor;
        passarVez();
    }

    public boolean chutarLetra(String id, char letra) {
        if (fase != FaseSala.JOGO_EM_ANDAMENTO) {
            throw new IllegalStateException("Letters can't be guessed in this phase.");
        }
        if (!id.equals(vezDe.getId())) {
            throw new IllegalArgumentException("It's not your turn.");
        }
        boolean acertou = jogo.tentarLetra(letra);

        if (acertou) {
            vezDe.adicionarPonto(PONTOS_POR_LETRA);
        }

        if (jogo.ganhou()) {
            vezDe.adicionarPonto(PONTOS_POR_VITORIA);
            fase = FaseSala.FIM_RODADA;
        } else if (jogo.perdeu()) {
            escolhedor.adicionarPonto(BONUS_ESCOLHEDOR);
            fase = FaseSala.FIM_RODADA;
        } else if (!acertou) {
            passarVez();
        }
        return acertou;
    }

    public boolean chutarPalavra(String id, String chute) {
        if (fase != FaseSala.JOGO_EM_ANDAMENTO) {
            throw new IllegalStateException("The word can't be guessed in this phase.");
        }
        if (!id.equals(vezDe.getId())) {
            throw new IllegalArgumentException("It's not your turn.");
        }

        boolean acertou = jogo.chutarPalavra(chute);

        if (acertou) {
            vezDe.adicionarPonto(BONUS_CHUTE_PALAVRA);
            fase = FaseSala.FIM_RODADA;
        } else if (jogo.perdeu()) {
            escolhedor.adicionarPonto(BONUS_ESCOLHEDOR);
            fase = FaseSala.FIM_RODADA;
        } else {
            passarVez();
        }

        return acertou;
    }

    public void proximaRodada (String id) {
        if (fase != FaseSala.FIM_RODADA) {
            throw new IllegalStateException("The next round can't start in this phase.");
        }
        if (!id.equals(dono.getId())) {
            throw new IllegalArgumentException("Only the room owner can start the next round.");
        }
        rodadaAtual++;
        jogo = null;
        vezDe= null;

        if (rodadaAtual > jogadores.size()) {
            fase = FaseSala.JOGO_FINALIZADO;
            escolhedor = null;
        } else {
            escolhedor = jogadores.get(rodadaAtual - 1);
            fase = FaseSala.ESCOLHENDO_PALAVRA;
        }

    }

    private void passarVez() {
        int posicaoAtual = jogadores.indexOf(vezDe);
        do {
            posicaoAtual = (posicaoAtual + 1) % jogadores.size();
        } while (jogadores.get(posicaoAtual).equals(escolhedor));
        vezDe = jogadores.get(posicaoAtual);
        
    }

    public void adicionarJogador(String id, String nome) {
        if (jogadores.size() >= MAX_JOGADORES) {
            throw new IllegalStateException("The room is full! No more players can join.");    
        }
        if (fase != FaseSala.AGUARDANDO_JOGADORES) {
            throw new IllegalStateException("Players can't join after the game has started.");
        }

        if (jogadorExiste(id)) {
            throw new IllegalArgumentException("You are already in the room.");
        }

        String nomeFinal = nome;
        int numero = 2;
        while (nomeExiste(nomeFinal)) {
            nomeFinal = nome + " " + numero;
            numero++;
        }

        

        Jogador novo = new Jogador (id, nomeFinal);
        jogadores.add(novo);
        if (dono == null) {
            dono = novo;
        }

    }

    

    public Jogador getDono(){
        return dono;
    }
    
    public FaseSala getFase() {
        return fase;
    }

    public List<Jogador> getJogadores() {
        return jogadores;
    }

    public Jogador getEscolhedor() {
        return escolhedor;
    }

    public Jogador getVezDe() {
        return vezDe;
    }

    public String getLinhas(){
        return jogo.getLinhas();
    }

    public String getPalavra() {
        return jogo.getPalavra();
    }

    public int getErros() {
        return jogo.getErros();
    }

    public int getRodadaAtual() {
        return rodadaAtual;
    }

    public List<Jogador> getRanking() {
        List<Jogador> ranking = new ArrayList<>(jogadores);
        ranking.sort(Comparator.comparingInt(Jogador::getPontos).reversed());
        return ranking;
    }

    private boolean nomeExiste(String nome) {
        for (Jogador jogador : jogadores) {
            if (jogador.getNome().equals(nome)) {
                return true;
            }
        }
        return false;
    }

    public void iniciarJogo(String id) {
        if (fase != FaseSala.AGUARDANDO_JOGADORES) {
            throw new IllegalStateException("The game has already started.");
        }
        if (jogadores.size() < MIN_JOGADORES) {
            throw new IllegalStateException("Not enough players to start the game. Minimum: " + MIN_JOGADORES);
        }
        if (!id.equals(dono.getId())) {
            throw new IllegalArgumentException("Only the room owner can start the game.");
        } 

        fase = FaseSala.ESCOLHENDO_PALAVRA;
        rodadaAtual = 1;
        escolhedor = jogadores.get(0);
    }

    private boolean jogadorExiste(String id) {
        for (Jogador jogador : jogadores) {
            if (jogador.getId().equals(id)) {
                return true;
            }
        }
        return false;
    }

    
}