package br.com.lucasribeiro.irpf;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class IRPFTest {

    private IRPF irpf;

    @BeforeEach
    void setUp() {
        irpf = new IRPF();
    }

    @Test
    void deveLancarExcecaoQuandoSalarioForNegativo() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            irpf.calcular(-500.00);
        });
        assertEquals("Valor inválido: salário não pode ser negativo", exception.getMessage());
    }

    @Test
    void deveRetornarIsentoQuandoSalarioForAteAMaximaDaPrimeiraFaixa() {
        assertEquals(0.00, irpf.calcular(1903.98), 0.01);
    }

    @Test
    void deveRetornarImpostoDaSegundaFaixaSalarial() {
        assertEquals(44.70, irpf.calcular(2500.00), 0.01);
    }

    @Test
    void deveRetornarImpostoDaTerceiraFaixaSalarial() {
        assertEquals(95.20, irpf.calcular(3000.00), 0.01);
    }

    @Test
    void deveRetornarImpostoDaQuartaFaixaSalarial() {
        assertEquals(376.37, irpf.calcular(4500.00), 0.01);
    }

    @Test
    void deveRetornarImpostoDaQuintaFaixaSalarial() {
        assertEquals(1055.64, irpf.calcular(7000.00), 0.01);
    }
}