package com.example;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

public class AvaliacaoTest {

    @Test
    void deveRetornarAvaliacaoComumComLibras() {
        Avaliacao prova = new Libras(new AvaliacaoComum());
        String esperado = "Avaliação Comum + Vídeo com Tradução em Libras";
        assertEquals(esperado, prova.getDescricao());
    }
    @Test
    void deveRetornarAvaliacaoComumComAudioDescricao() {
        Avaliacao prova = new AudioDescricao(new AvaliacaoComum());
        String esperado = "Avaliação Comum + Narração de Imagens";
        assertEquals(esperado, prova.getDescricao());
    }
    @Test
    void deveRetornarAvaliacaoComumComTempoEstendido() {
        Avaliacao prova = new TempoEstendido(new AvaliacaoComum());
        String esperado = "Avaliação Comum + Tempo Adicional (60 min)";
        assertEquals(esperado, prova.getDescricao());
    }
    @Test
    void deveRetornarAvaliacaoComLibrasAudioDescricao() {
        Avaliacao prova = new AudioDescricao(new Libras(new AvaliacaoComum()));
        String esperado = "Avaliação Comum + Vídeo com Tradução em Libras + Narração de Imagens";
        assertEquals(esperado, prova.getDescricao());
    }
    @Test
    void deveRetornarAvaliacaoComLibrasTempoEstendido() {
        Avaliacao prova = new TempoEstendido(new Libras(new AvaliacaoComum()));
        String esperado = "Avaliação Comum + Vídeo com Tradução em Libras + Tempo Adicional (60 min)";
        assertEquals(esperado, prova.getDescricao());
    }
    @Test
    void deveRetornarAvaliacaoComTempoEstendidoAudioDescricao() {
        Avaliacao prova = new AudioDescricao(new TempoEstendido(new AvaliacaoComum()));
        String esperado = "Avaliação Comum + Tempo Adicional (60 min) + Narração de Imagens";
        assertEquals(esperado, prova.getDescricao());
    }
    @Test
    void deveRetornarAvaliacaoComLibrasAudioDescricaoTempoEstendido() {
        Avaliacao prova = new TempoEstendido( new AudioDescricao(new Libras(new AvaliacaoComum())));
        String esperado = "Avaliação Comum + Vídeo com Tradução em Libras + Narração de Imagens + Tempo Adicional (60 min)";
        assertEquals(esperado, prova.getDescricao());
    }
}
