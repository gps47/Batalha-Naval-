package org.example;

/******************************************************************************
 Main.java

 Classe Principal do jogo Batalha Naval.

 @author Leonardo Silva

 Link com regras principais do jogo:
 https://pt.wikipedia.org/wiki/Batalha_naval_(jogo)

 Os tipos básicos de navios são: porta-aviões (cinco quadrados),
 navios-tanque (quatro quadrados),
 contratorpedeiros (três quadrados) e submarinos (dois quadrados).
 Vale notar que os quadrados que compõem um navio devem estar conectados e em fila reta.
 *******************************************************************************/
import org.example.ui.TelaJogo;

import javax.swing.SwingUtilities;
import java.util.Random;

public class Main
{
    private final static int TAMANHO_PORTA_AVIAO = 5;
    private final static int TAMANHO_NAVIO_TANQUE = 4;
    private final static int TAMANHO_CONTRATORPEDEIRO = 3;
    private final static int TAMANHO_SUBMARINO = 2;

    private final static int HORIZONTAL = 0;
    private final static int VERTICAL = 1;

    public final static int NLINHAS_TABULEIRO = 10;
    public final static int NCOLUNAS_TABULEIRO = 10;

    // ATIVIDADE 3: número máximo de jogadas por jogador. Padrão = 10.
    public static int maxJogadas = 10;

    public static Jogador jogador1;
    public static Jogador jogador2;

    public static void main(String[] args) {
        // ATIVIDADE 3: se o usuário passou um número como argumento, usa ele como máximo de jogadas.
        if (args.length > 0) {
            try {
                maxJogadas = Integer.parseInt(args[0]);
                if (maxJogadas <= 0) {
                    throw new NumberFormatException("o valor deve ser maior que zero");
                }
            } catch (NumberFormatException nfe) {
                System.err.println("Argumento inválido (" + nfe.getMessage() + "). Usando 10 jogadas.");
                maxJogadas = 10;
            }
        }

        inicializaJogo();

        // ATIVIDADE 1 e 2: abre a tela. O Swing deve ser iniciado na thread de eventos.
        SwingUtilities.invokeLater(() -> new TelaJogo().setVisible(true));
    }

    public static void inicializaJogo() {
        jogador1 = new Jogador("Eu");
        colocaNavioTabuleiro(new Contratorpedeiro(TAMANHO_CONTRATORPEDEIRO, 'C'), jogador1.getTabuleiro());
        colocaNavioTabuleiro(new PortaAviao(TAMANHO_PORTA_AVIAO, 'A'), jogador1.getTabuleiro());
        colocaNavioTabuleiro(new NavioTanque(TAMANHO_NAVIO_TANQUE, 'T'), jogador1.getTabuleiro());
        colocaNavioTabuleiro(new Submarino(TAMANHO_SUBMARINO, 'S'), jogador1.getTabuleiro());
        jogador2 = new Jogador("Computador");
        colocaNavioTabuleiro(new Contratorpedeiro(TAMANHO_CONTRATORPEDEIRO, 'C'), jogador2.getTabuleiro());
        colocaNavioTabuleiro(new PortaAviao(TAMANHO_PORTA_AVIAO, 'A'), jogador2.getTabuleiro());
        colocaNavioTabuleiro(new NavioTanque(TAMANHO_NAVIO_TANQUE, 'T'), jogador2.getTabuleiro());
        colocaNavioTabuleiro(new Submarino(TAMANHO_SUBMARINO, 'S'), jogador2.getTabuleiro());
    }

    /* ---------- REGRAS DA JOGADA (ficam aqui, fora da tela) ---------- */

    // O atacante atira no tabuleiro do alvo. Retorna true se acertou um navio.
    public static boolean realizaJogada(Jogador atacante, Jogador alvo, int linha, int coluna) {
        boolean acertou = alvo.getTabuleiro().atira(linha, coluna);
        atacante.registraJogada(acertou);
        return acertou;
    }

    // O computador sorteia uma posição que ainda não foi jogada no tabuleiro do jogador 1 e atira.
    public static void jogadaComputador() {
        Random random = new Random();
        Tabuleiro alvo = jogador1.getTabuleiro();
        int linha, coluna;
        do {
            linha = random.nextInt(NLINHAS_TABULEIRO);
            coluna = random.nextInt(NCOLUNAS_TABULEIRO);
        } while (alvo.foiRevelada(linha, coluna));
        realizaJogada(jogador2, jogador1, linha, coluna);
    }

    // ATIVIDADE 3: o jogo termina quando os dois jogadores atingiram o máximo de jogadas.
    public static boolean jogoTerminou() {
        return jogador1.getJogadasFeitas() >= maxJogadas
            && jogador2.getJogadasFeitas() >= maxJogadas;
    }

    /* ---------- CÓDIGO ORIGINAL (sem alterações) ---------- */

    /*
     * Objetivo: Distribuir o navio em uma posição do tabuleiro, de forma aleatória.
     * TODO:
     *  - Colocar um timeout para não correr o risco de ficar preso indefinidamente sorteando posições inválidas.
     */
    public static void colocaNavioTabuleiro(Navio navio, Tabuleiro tabuleiro) {
        Random random = new Random();
        int posicao, linha, coluna, orientacao;

        do {
            posicao = random.nextInt(NLINHAS_TABULEIRO * NCOLUNAS_TABULEIRO);
            linha = posicao / NCOLUNAS_TABULEIRO;
            coluna = posicao % NCOLUNAS_TABULEIRO;
            orientacao = random.nextInt(2);
        } while (! posicaoOkNavio(linha, coluna, orientacao, navio.getTamanho(), tabuleiro.getMatriz()));
        incluiNavioTabuleiro(linha, coluna, orientacao, navio, tabuleiro.getMatriz());
    }

    public static void incluiNavioTabuleiro (int linha, int coluna,
                                             int orientacao, Navio navio, Compartimento[][] matriz) {
        if (orientacao == HORIZONTAL) {
            for(int j=coluna; j<(coluna+navio.getTamanho()); j++)
                matriz[linha][j] = new Compartimento(navio, (j-coluna));
        } else {
            for(int i=linha; i<(linha+navio.getTamanho()); i++)
                matriz[i][coluna] = new Compartimento(navio, (i-linha));
        }
    }

    /*
     * Verifica se a coordenada do tabuleiro pode receber um navio do tamanho informado.
     */
    public static boolean posicaoOkNavio(int linha, int coluna,
                                         int orientacao, int tamanhoNavio, Compartimento[][] matriz) {
        if (orientacao == HORIZONTAL) {
            if (coluna + tamanhoNavio > NCOLUNAS_TABULEIRO)
                return false;
            for(int j=coluna; j<(coluna+tamanhoNavio); j++) {
                if (matriz[linha][j] != null)
                    return false;
            }
        } else {
            if (linha + tamanhoNavio > NLINHAS_TABULEIRO)
                return false;
            for(int i=linha; i<(linha+tamanhoNavio); i++) {
                if (matriz[i][coluna] != null)
                    return false;
            }
        }
        return true;
    }
}
