package com.example;

public class Libras extends AvaliacaoDecorator{
    public Libras(Avaliacao avaliacao) { 
        super(avaliacao); 
    }

    public String getDescricao() {
        return super.getDescricao() + " + Vídeo com Tradução em Libras";
    }
}
