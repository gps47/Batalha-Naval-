package org.example;

/****************************
 Compartimento.java
 Descriçao: Classe que representa uma das partes de um navio.
 @author: Leonardo Silva
 ******************************/
public class Compartimento {
    private Navio navio;
    private int id;
    private boolean atingido;   // ATIVIDADE 1: guarda se este compartimento já foi atingido

    public Compartimento(Navio nv, int id) {
        this.navio = nv;
        this.id = id;
        this.atingido = false;  // começa sem ter sido atingido
    }

    public Navio getNavio() { return this.navio; }
    public int getId() { return this.id; }

    public boolean isAtingido() { return this.atingido; }
    public void setAtingido(boolean atingido) { this.atingido = atingido; }
}
