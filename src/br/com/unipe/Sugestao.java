package br.com.unipe;

import lombok.Getter;

@Getter
public class Sugestao {
    private final String nome;
    private final int amigosEmComum;

    public Sugestao(String nome, int amigosEmComum) {
        this.nome = nome;
        this.amigosEmComum = amigosEmComum;
    }

    @Override
    public String toString() {
        return nome + " (" + amigosEmComum + " amigo(s) em comum)";
    }
}