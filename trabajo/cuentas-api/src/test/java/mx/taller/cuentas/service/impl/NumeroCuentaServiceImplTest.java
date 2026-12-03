package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class NumeroCuentaServiceImplTest {

    private NumeroCuentaServiceImpl numeroCuentaService;

    @BeforeEach
    void setUp() {
        numeroCuentaService = new NumeroCuentaServiceImpl();
    }

    @Test
    void siguienteDevuelveUnNumeroDeExactamenteDiezDigitos() {
        String numero = numeroCuentaService.siguiente();

        assertTrue(numero.matches("\\d{10}"));
    }

    @Test
    void llamadasConsecutivasDevuelvenNumerosDistintosYConsecutivos() {
        String primero = numeroCuentaService.siguiente();
        String segundo = numeroCuentaService.siguiente();

        assertNotEquals(primero, segundo);
        assertEquals(Long.parseLong(primero) + 1, Long.parseLong(segundo));
    }
}
