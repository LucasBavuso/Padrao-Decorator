package com.example;

public class AudioDescricao extends AvaliacaoDecorator {
    public AudioDescricao(Avaliacao avaliacao) {
        super(avaliacao);
    }

    public String getDescricao() {
        return super.getDescricao() + " + Narração de Imagens";
    }

}