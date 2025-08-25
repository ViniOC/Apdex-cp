package org.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

// NOME: Vinicius de Oliveira Coutinho
// RM:   556182
class ApdexTest {

    Apdex apdex;

    @BeforeEach
    void setup() {
        apdex = new Apdex();
    }

    @Test
    void validarApdexExcelente() {
        // 100% satisfeitos
        double score = apdex.calculate(556182, 0, 556182);
        assertEquals(1.0, score, 0.001);
    }

    @Test
    void validarApdexBom() {
        // Aproximadamente 89% -> Bom
        double score = apdex.calculate(473000, 26745, 556182);
        assertEquals(0.89, score, 0.01);
    }

    @Test
    void validarApdexRazoavel() {
        // Aproximadamente 80% -> Razoável
        double score = apdex.calculate(417000, 44582, 556182);
        assertEquals(0.80, score, 0.01);
    }

    @Test
    void validarApdexRuim() {
        // Aproximadamente 59% -> Ruim
        double score = apdex.calculate(328000, 0, 556182);
        assertEquals(0.59, score, 0.01);
    }

    @Test
    void validarApdexInaceitavel() {
        // Aproximadamente 46% -> Inaceitável
        double score = apdex.calculate(128000, 256000, 556182);
        assertEquals(0.46, score, 0.01);
    }

}