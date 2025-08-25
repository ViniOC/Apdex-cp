// NOME: Vinicius de Oliveira Coutinho
// RM:   556182
package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApdexTest {

    Apdex apdex;
    final int RM = 556182;

    @BeforeEach
    void setup() {
        apdex = new Apdex();
    }

    @Test
    void validarApdexExcelente() {
        double score = apdex.calculate(RM, 0, RM);
        assertEquals(1.0, score, 0.001);
    }

    @Test
    void validarApdexBom() {
        // round(0.89 * 556182) = 495002
        double score = apdex.calculate(495002, 0, RM);
        assertEquals(0.89, score, 0.001);
    }

    @Test
    void validarApdexRazoavel() {
        // round(0.80 * 556182) = 444946
        double score = apdex.calculate(444946, 0, RM);
        assertEquals(0.80, score, 0.001);
    }

    @Test
    void validarApdexRuim() {
        // round(0.59 * 556182) = 328147
        double score = apdex.calculate(328147, 0, RM);
        assertEquals(0.59, score, 0.001);
    }

    @Test
    void validarApdexInaceitavel() {
        // round(0.46 * 556182) = 255844
        double score = apdex.calculate(255844, 0, RM);
        assertEquals(0.46, score, 0.001);
    }
}
