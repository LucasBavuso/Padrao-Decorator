package com.example;

public abstract class AvaliacaoDecorator implements Avaliacao {
    private Avaliacao avaliacao;

    public AvaliacaoDecorator(Avaliacao avaliacao) {
        this.avaliacao = avaliacao;
    }

    public String getDescricao() { 
        return this.avaliacao.getDescricao(); // Repassa a chamada
    }
}
