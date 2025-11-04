package at;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculadoraTest {

    @Test
    void testSomar_HappyPath() {
        Calculadora calculadora = new Calculadora();
        int a = 2;
        int b = 3;
        int resultado = calculadora.somar(a, b);
        Assertions.assertEquals(5, resultado);
    }

    @Test
    void testSubtrair_QuatroFases() {
        Calculadora calculadora = new Calculadora();
        int a = 10;
        int b = 4;
        int resultado = calculadora.subtrair(a, b);
        Assertions.assertEquals(6, resultado);
        calculadora = null;
    }

    @Test
    void testDividir_HappyPath() {
        Calculadora calculadora = new Calculadora();
        int resultado = calculadora.dividir(10, 2);
        Assertions.assertEquals(5, resultado);
    }

    @Test
    void testDividir_DivisaoPorZero() {
        Calculadora calculadora = new Calculadora();
        Assertions.assertThrows(ArithmeticException.class, () -> calculadora.dividir(10, 0));
    }
}
