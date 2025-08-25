//Julia Monteiro RM 557023

package br.com.juliamonteiro.cp4;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ApdexTest {

    private Apdex apdex;
    private final int total = 557023; // total de amostras usadas nos testes

    @BeforeEach
    void init() {
        apdex = new Apdex();
    }


    @Test
    void deveCalcularApdexExcelente() {
        float valor = apdex.calculateApdexScore(520000, 1500, total);
        assertEquals(0.93, valor, 0.01);
    }

    @Test
    void deveCalcularApdexBom() {
        float valor = apdex.calculateApdexScore(480000, 2500, total);
        assertEquals(0.86, valor, 0.01);
    }

    @Test
    void deveCalcularApdexRazoavel() {
        float valor = apdex.calculateApdexScore(390000, 3500, total);
        assertEquals(0.70, valor, 0.01);
    }

    @Test
    void deveCalcularApdexRuim() {
        float valor = apdex.calculateApdexScore(280000, 4500, total);
        assertEquals(0.50, valor, 0.01);
    }

    @Test
    void deveCalcularApdexInaceitavel() {
        float valor = apdex.calculateApdexScore(120000, 6000, total);
        assertEquals(0.22, valor, 0.01);
    }


    @Test
    void deveClassificarComoExcelente() {
        String classe = apdex.getApdexClassification(0.95f);
        assertEquals("Excelente", classe);
    }

    @Test
    void deveClassificarComoBom() {
        String classe = apdex.getApdexClassification(0.87f);
        assertEquals("Bom", classe);
    }

    @Test
    void deveClassificarComoRazoavel() {
        String classe = apdex.getApdexClassification(0.75f);
        assertEquals("Razoável", classe);
    }

    @Test
    void deveClassificarComoRuim() {
        String classe = apdex.getApdexClassification(0.55f);
        assertEquals("Ruim", classe);
    }

    @Test
    void deveClassificarComoInaceitavel() {
        String classe = apdex.getApdexClassification(0.35f);
        assertEquals("Inaceitável", classe);
    }
}
