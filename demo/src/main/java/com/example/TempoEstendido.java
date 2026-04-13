package com.example;

public class TempoEstendido extends AvaliacaoDecorator {
    public TempoEstendido(Avaliacao avaliacao) {
        super(avaliacao);
    }

    public String getDescricao() {
        return super.getDescricao() + " + Tempo Adicional (60 min)";
    }
}
