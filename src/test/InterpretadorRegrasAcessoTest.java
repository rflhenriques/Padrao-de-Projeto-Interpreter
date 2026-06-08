package test;

import main.*;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class InterpretadorRegrasAcessoTest {

    @Test
    void deveValidarRegraE_Verdadeiro() {
        InterpretadorRegra interpretador = new InterpretadorRegrasAcesso("true AND true");
        assertTrue(interpretador.interpretar());
    }

    @Test
    void deveValidarRegraE_Falso() {
        InterpretadorRegra interpretador = new InterpretadorRegrasAcesso("true AND false");
        assertFalse(interpretador.interpretar());
    }

    @Test
    void deveValidarRegraOu_Verdadeiro() {
        InterpretadorRegra interpretador = new InterpretadorRegrasAcesso("false OR true");
        assertTrue(interpretador.interpretar());
    }

    @Test
    void deveValidarRegraCombinada() {
        InterpretadorRegra interpretador = new InterpretadorRegrasAcesso("false OR true AND false");
        assertFalse(interpretador.interpretar());
    }

    @Test
    void deveRetornarExcecaoElementoInvalido() {
        try {
            InterpretadorRegra interpretador = new InterpretadorRegrasAcesso("true XOR true");
            interpretador.interpretar();
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Regra com elemento inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoRegraInvalida() {
        try {
            InterpretadorRegra interpretador = new InterpretadorRegrasAcesso("true AND");
            interpretador.interpretar();
            fail();
        } catch(IllegalArgumentException e) {
            assertEquals("Regra inválida", e.getMessage());
        }
    }
}