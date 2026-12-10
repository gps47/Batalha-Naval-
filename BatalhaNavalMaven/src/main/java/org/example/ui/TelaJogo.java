package org.example.ui;

import org.example.Compartimento;
import org.example.Jogador;
import org.example.Main;
import org.example.Tabuleiro;

import javax.swing.*;
import java.awt.*;

/****************************
 TelaJogo.java
 Descrição: Tela (frame) do jogo, feita com Java Swing.
 Fica no pacote org.example.ui, separada das regras de negócio (org.example).
 Esta classe só DESENHA e RECEBE CLIQUES; quem decide o que acontece é a classe Main.
 ****************************/
public class TelaJogo extends JFrame {

    // Matrizes de botões: cada botão representa uma posição do tabuleiro.
    private JButton[][] btnJogador;      // tabuleiro do jogador 1 (o computador atira nele)
    private JButton[][] btnAdversario;   // tabuleiro do computador (o jogador clica nele)

    private JLabel lblPlacar;            // mostra acertos e jogadas de cada um
    private JLabel lblStatus;            // mostra mensagens ("acertou", "errou"...)

    public TelaJogo() {
        super("Batalha Naval");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        btnJogador = new JButton[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];
        btnAdversario = new JButton[Main.NLINHAS_TABULEIRO][Main.NCOLUNAS_TABULEIRO];

        // Os dois tabuleiros lado a lado (1 linha, 2 colunas)
        JPanel pnlTabuleiros = new JPanel(new GridLayout(1, 2, 20, 0));
        pnlTabuleiros.add(criaPainelTabuleiro(Main.jogador1.getNickname(), btnJogador, false));
        pnlTabuleiros.add(criaPainelTabuleiro(Main.jogador2.getNickname(), btnAdversario, true));
        add(pnlTabuleiros, BorderLayout.CENTER);

        // Parte de baixo: placar e mensagem
        JPanel pnlInfo = new JPanel(new GridLayout(2, 1));
        lblPlacar = new JLabel("", SwingConstants.CENTER);
        lblStatus = new JLabel("Clique em uma posição do tabuleiro do computador.", SwingConstants.CENTER);
        pnlInfo.add(lblPlacar);
        pnlInfo.add(lblStatus);
        add(pnlInfo, BorderLayout.SOUTH);

        atualizaTela();
        pack();                          // ajusta o tamanho da janela aos componentes
        setLocationRelativeTo(null);     // centraliza na tela
    }

    // Monta um tabuleiro: título + letras (A..J) + números (1..10) + grade de botões.
    // 'clicavel' é true só para o tabuleiro do adversário (é nele que o jogador atira).
    private JPanel criaPainelTabuleiro(String nome, JButton[][] botoes, boolean clicavel) {
        JPanel pnlTabuleiro = new JPanel(new BorderLayout());
        pnlTabuleiro.add(new JLabel("Tabuleiro de " + nome, SwingConstants.CENTER), BorderLayout.NORTH);

        int nl = Main.NLINHAS_TABULEIRO;
        int nc = Main.NCOLUNAS_TABULEIRO;
        JPanel pnlGrade = new JPanel(new GridLayout(nl + 1, nc + 1));   // +1 para os cabeçalhos

        // Primeira linha: canto vazio + números das colunas
        pnlGrade.add(new JLabel(""));
        for (int j = 0; j < nc; j++) {
            pnlGrade.add(new JLabel(String.valueOf(j + 1), SwingConstants.CENTER));
        }

        // Demais linhas: letra da linha + botões
        for (int i = 0; i < nl; i++) {
            pnlGrade.add(new JLabel(String.valueOf((char) ('A' + i)), SwingConstants.CENTER));
            for (int j = 0; j < nc; j++) {
                JButton btn = new JButton();
                btn.setPreferredSize(new Dimension(40, 40));
                btn.setOpaque(true);
                btn.setFocusable(false);
                botoes[i][j] = btn;

                if (clicavel) {
                    // ATIVIDADE 2: evento de clique. Guardamos linha e coluna em variáveis
                    // 'final' para que o clique saiba qual posição foi escolhida.
                    final int linha = i, coluna = j;
                    btn.addActionListener(e -> aoClicarPosicao(linha, coluna));
                } else {
                    btn.setEnabled(false);   // o jogador não atira no próprio tabuleiro
                }
                pnlGrade.add(btn);
            }
        }
        pnlTabuleiro.add(pnlGrade, BorderLayout.CENTER);
        return pnlTabuleiro;
    }

    // ATIVIDADE 2: executado quando o jogador clica numa posição do tabuleiro adversário.
    private void aoClicarPosicao(int linha, int coluna) {
        // Não deixa jogar duas vezes na mesma posição (e não gasta a jogada)
        if (Main.jogador2.getTabuleiro().foiRevelada(linha, coluna)) {
            lblStatus.setText("Você já jogou nessa posição! Escolha outra.");
            return;
        }

        // A lógica fica na classe Main (regras de negócio), a tela só chama.
        boolean acertou = Main.realizaJogada(Main.jogador1, Main.jogador2, linha, coluna);
        Main.jogadaComputador();     // depois do jogador, o computador joga

        lblStatus.setText(acertou ? "Você acertou um navio!" : "Você errou (água).");
        atualizaTela();

        if (Main.jogoTerminou()) {
            fimDeJogo();
        }
    }

    // ATIVIDADE 1: redesenha os dois tabuleiros e o placar.
    private void atualizaTela() {
        atualizaBotoes(btnJogador, Main.jogador1.getTabuleiro());
        atualizaBotoes(btnAdversario, Main.jogador2.getTabuleiro());
        lblPlacar.setText(String.format("%s: %d acertos (%d/%d jogadas)   |   %s: %d acertos (%d/%d jogadas)",
                Main.jogador1.getNickname(), Main.jogador1.getScore(), Main.jogador1.getJogadasFeitas(), Main.maxJogadas,
                Main.jogador2.getNickname(), Main.jogador2.getScore(), Main.jogador2.getJogadasFeitas(), Main.maxJogadas));
    }

    // ATIVIDADE 1: só mostra o que já foi jogado. As posições não jogadas continuam escondidas.
    private void atualizaBotoes(JButton[][] botoes, Tabuleiro tabuleiro) {
        Compartimento[][] matriz = tabuleiro.getMatriz();
        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                JButton btn = botoes[i][j];
                if (!tabuleiro.foiRevelada(i, j)) {
                    continue;                                   // escondida: botão fica vazio
                }
                if (matriz[i][j] != null) {                     // acertou parte de um navio
                    btn.setText(String.valueOf(matriz[i][j].getNavio().getSimbolo()));
                    btn.setBackground(Color.RED);
                } else {                                        // água
                    btn.setText("~");
                    btn.setBackground(Color.CYAN);
                }
            }
        }
    }

    // ATIVIDADE 3: fim do jogo. Vence quem acertou mais compartimentos.
    private void fimDeJogo() {
        Jogador j1 = Main.jogador1;
        Jogador j2 = Main.jogador2;

        String resultado;
        if (j1.getScore() > j2.getScore()) {
            resultado = j1.getNickname() + " venceu!";
        } else if (j2.getScore() > j1.getScore()) {
            resultado = j2.getNickname() + " venceu!";
        } else {
            resultado = "Empate!";
        }

        // Impede novos cliques
        for (JButton[] linha : btnAdversario) {
            for (JButton btn : linha) {
                btn.setEnabled(false);
            }
        }
        lblStatus.setText("Fim de jogo! " + resultado);
        JOptionPane.showMessageDialog(this,
                resultado + "\n" + j1.getNickname() + ": " + j1.getScore() + " acertos\n"
                        + j2.getNickname() + ": " + j2.getScore() + " acertos",
                "Fim de jogo", JOptionPane.INFORMATION_MESSAGE);
    }
}
