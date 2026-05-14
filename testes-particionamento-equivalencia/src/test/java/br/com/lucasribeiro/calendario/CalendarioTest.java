package br.com.lucasribeiro.calendario;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;

public class CalendarioTest {
    
    private Calendario calendario;

    @BeforeEach
    void setUp() {
        calendario = new Calendario();
    }


    // 1. Por quantidade de parâmetros

    @Test
    void deveRetornarMesCorrenteDoAnoAtualQuandoNenhumParametroForPassado() {
        String resultado = calendario.getCalendario();
        assertNotNull(resultado);
    }

    @Test
    void deveRetornarTodosOsMesesDoAnoQuandoApenasOAnoForPassado() {
        String resultado = calendario.getCalendario("2026");
        assertNotNull(resultado);
        assertTrue(resultado.contains("2026"));
    }

    @Test
    void deveRetornarCalendarioDoMesEspecificoQuandoMesEAnoForemPassados() {
        String resultado = calendario.getCalendario("5", "2026");
        assertNotNull(resultado);
        assertTrue(resultado.contains("2026"));
    }

    @Test
    void deveIgnorarParametrosExcedentesEExibirCalendarioCorretamente() {
        String resultado = calendario.getCalendario("6", "2026", "1", "2", "3", "4");
        assertNotNull(resultado);
        assertTrue(resultado.contains("2026"));
    }

    // 2. Por Ano

    @Test
    void deveLancarExcecaoQuandoAnoForAbaixoDaFaixaPermitida() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calendario.getCalendario("0");
        });
        assertEquals("Ano inválido", exception.getMessage());
    }
    
    @Test
    void deveRetornarCalendarioQuandoAnoEstiverNoLimiteInferiorDaFaixa() {
        String resultado = calendario.getCalendario("1");
        assertNotNull(resultado);
    }

    @Test
    void deveRetornarCalendarioQuandoAnoForValido() {
        String resultado = calendario.getCalendario("2026");
        assertNotNull(resultado);
    }

    @Test
    void deveRetornarCalendarioQuandoAnoEstiverNoLimiteSuperiorDaFaixa() {
        String resultado = calendario.getCalendario("9999");
        assertNotNull(resultado);
    }

    @Test
    void deveLancarExcecaoQuandoAnoForAcimaDaFaixaPermitida() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calendario.getCalendario("10000");
        });
        assertEquals("Ano inválido", exception.getMessage());
    }

    // 3. Por Mês

    @Test
    void deveLancarExcecaoQuandoMesForAbaixoDaFaixaPermitida() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calendario.getCalendario("0", "2026");
        });
        assertEquals("Mês inválido", exception.getMessage());
    }

    @Test
    void deveRetornarCalendarioQuandoMesEstiverNoLimiteInferiorDaFaixa() {
        String resultado = calendario.getCalendario("1", "2026");
        assertNotNull(resultado);
    }

    @Test
    void deveRetornarCalendarioQuandoMesForValido() {
        String resultado = calendario.getCalendario("5", "2026");
        assertNotNull(resultado);
    }

    @Test
    void deveRetornarCalendarioQuandoMesEstiverNoLimiteSuperiorDaFaixa() {
        String resultado = calendario.getCalendario("12", "2026");
        assertNotNull(resultado);
    }

    @Test
    void deveRetornarCalendarioQuandoMesEstiverNoLimiteSuperiorDaFaixa() {
        String resultado = calendario.getCalendario("12", "2026");
        assertNotNull(resultado);
    }

    @Test
    void deveLancarExcecaoQuandoMesForAcimaDaFaixaPermitida() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            calendario.getCalendario("13", "2026");
        });
        assertEquals("Mês inválido", exception.getMessage());
    }

    // 4. Reforma do Calendário Gregoriano

    @Test
    void deveConsiderarAReformaGregorianaEliminandoDezDiasEmSetembroDe1752() {
        String resultado = calendario.getCalendario("9", "1752");
        assertNotNull(resultado);
        
        assertTrue(resultado.contains(" 1  2  3  4 15 16"));
        assertFalse(resultado.contains(" 5 "));
    }

    @Test
    void deveExibirMesDeOutubroDe1752Normalmente() {
        String resultado = calendario.getCalendario("10", "1752");
        assertNotNull(resultado);
        
        assertTrue(resultado.contains(" 1  2  3  4  5  6 ")); 
        assertTrue(resultado.contains("1752"));
    }
}
