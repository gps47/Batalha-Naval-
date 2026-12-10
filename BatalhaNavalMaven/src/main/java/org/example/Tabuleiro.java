package org.example;

/****************************
 Tabuleiro.java
 Descriçao: Classe que representa o tabuleiro do jogo.
 @author: Leonardo Silva
 ****************************/
public class Tabuleiro {
    private int nLinhas;
    private int nColunas;
    private Compartimento[][] matriz;

    // ATIVIDADE 1: a matriz acima tem null onde há água, então ela não diz se a água já foi
    // "jogada". Esta segunda matriz guarda, para CADA posição, se ela já foi escolhida.
    private boolean[][] reveladas;

    public Tabuleiro(int nLinhas, int nColunas) {
        this.nLinhas = nLinhas;
        this.nColunas = nColunas;
        this.matriz = new Compartimento[nLinhas][nColunas];
        this.reveladas = new boolean[nLinhas][nColunas];   // tudo false = tudo escondido
    }

    public void inicializa() {
        for (int i = 0; i < nLinhas; i++) {
            for (int j = 0; j < nColunas; j++) {
                matriz[i][j] = null;
            }
        }
    }

    public Compartimento[][] getMatriz() {
        return this.matriz;
    }

    // Informa se a posição já foi jogada.
    public boolean foiRevelada(int linha, int coluna) {
        return reveladas[linha][coluna];
    }

    // Executa um tiro na posição. Retorna true se acertou um navio.
    public boolean atira(int linha, int coluna) {
        reveladas[linha][coluna] = true;            // marca a posição como já jogada
        Compartimento comp = matriz[linha][coluna];
        if (comp != null) {
            comp.setAtingido(true);                 // acertou: marca o compartimento do navio
            return true;
        }
        return false;                               // errou: era água
    }
}
