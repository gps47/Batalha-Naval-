package org.example;

/****************************
 Jogador.java
 Descriçao: Classe que representa um jogador do jogo.
 @author: Leonardo Silva
 ****************************/
public class Jogador {
    private String nickname;
    private int score;             // ATIVIDADE 3: número de compartimentos acertados
    private int jogadasFeitas;     // ATIVIDADE 3: quantas jogadas já fez
    private Tabuleiro tabuleiro;

    public Jogador(String nickname) {
        this.nickname = nickname;
        this.score = 0;
        this.jogadasFeitas = 0;
        this.tabuleiro = new Tabuleiro(Main.NLINHAS_TABULEIRO, Main.NCOLUNAS_TABULEIRO);
        this.tabuleiro.inicializa();
    }

    // Chamado a cada jogada: conta a jogada e, se acertou, soma um ponto.
    public void registraJogada(boolean acertou) {
        jogadasFeitas++;
        if (acertou) score++;
    }

    public String getNickname() { return this.nickname; }
    public int getScore() { return this.score; }
    public int getJogadasFeitas() { return this.jogadasFeitas; }
    public Tabuleiro getTabuleiro() { return this.tabuleiro; }
}
