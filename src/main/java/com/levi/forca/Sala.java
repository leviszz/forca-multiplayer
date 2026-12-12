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

    public void escolherPalavra(String nome, String palavra) {
        if (fase != FaseSala.ESCOLHENDO_PALAVRA) {
            throw new IllegalStateException("Não é possível escolher a palavra nesta fase.");
        }
        if (!nome.equals(escolhedor.getNome())) {
            throw new IllegalArgumentException("Apenas o escolhedor pode escolher a palavra.");
        }
        jogo = new JogoForca(palavra);
        fase = FaseSala.JOGO_EM_ANDAMENTO;
        vezDe = escolhedor;
        passarVez();
    }

    public boolean chutarLetra(String nome, char letra) {
        if (fase != FaseSala.JOGO_EM_ANDAMENTO) {
            throw new IllegalStateException("Não é possível chutar letras nesta fase.");
        }
        if (!nome.equals(vezDe.getNome())) {
            throw new IllegalArgumentException("Não é a vez do jogador " + nome + ".");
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

    public boolean chutarPalavra(String nome, String chute) {
        if (fase != FaseSala.JOGO_EM_ANDAMENTO) {
            throw new IllegalStateException("Não é possível chutar a palavra nesta fase.");
        }
        if (!nome.equals(vezDe.getNome())) {
            throw new IllegalArgumentException("Não é a vez do jogador " + nome + ".");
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

    public void proximaRodada (String nome) {
        if (fase != FaseSala.FIM_RODADA) {
            throw new IllegalStateException("Não é possível iniciar a próxima rodada nesta fase.");
        }
        if (!nome.equals(dono.getNome())) {
            throw new IllegalArgumentException("Apenas o dono da sala pode iniciar a próxima rodada.");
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
            throw new IllegalStateException("Sala cheia! Não é possível adicionar mais jogadores.");    
        }
        if (fase != FaseSala.AGUARDANDO_JOGADORES) {
            throw new IllegalStateException("Não é possível adicionar jogadores após o início do jogo.");
        }

        if (jogadorExiste(id)) {
            throw new IllegalArgumentException("O jogador com id " + id + " já está na sala.");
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

    public void iniciarJogo(String nome) {
        if (fase != FaseSala.AGUARDANDO_JOGADORES) {
            throw new IllegalStateException("O jogo já foi iniciado.");
        }
        if (jogadores.size() < MIN_JOGADORES) {
            throw new IllegalStateException("É necessário pelo menos " + MIN_JOGADORES + " jogadores para iniciar o jogo.");
        }
        if (!nome.equals(dono.getNome())) {
            throw new IllegalArgumentException("Apenas o dono da sala pode iniciar o jogo.");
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