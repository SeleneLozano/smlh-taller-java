package mx.taller.cuentas.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import mx.taller.cuentas.enums.EstatusCuenta;
import mx.taller.cuentas.model.Cuenta;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;

@DataJpaTest
class CuentaRepositoryTest {

    private final CuentaRepository cuentaRepository;
    private final TestEntityManager entityManager;

    @Autowired
    CuentaRepositoryTest(CuentaRepository cuentaRepository, TestEntityManager entityManager) {
        this.cuentaRepository = cuentaRepository;
        this.entityManager = entityManager;
    }

    @Test
    @DisplayName("Asigna un id al guardar una cuenta nueva")
    void asignaIdAlGuardarCuentaNueva() {
        Cuenta cuenta = new Cuenta("1000000005", "Carlos Pérez", new BigDecimal("100.00"));

        assertNull(cuenta.getId());

        Cuenta cuentaGuardada = cuentaRepository.save(cuenta);

        assertNotNull(cuentaGuardada.getId());
    }

    @Test
    @DisplayName("Busca una cuenta por su número")
    void encuentraCuentaPorNumero() {
        Cuenta cuenta = guardarCuenta("1000000001", "Ana López");
        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> resultado = cuentaRepository.findByNumero("1000000001");
        Optional<Cuenta> inexistente = cuentaRepository.findByNumero("9999999999");

        assertTrue(resultado.isPresent());
        assertEquals(cuenta.getId(), resultado.orElseThrow().getId());
        assertFalse(inexistente.isPresent());
    }

    @Test
    @DisplayName("Busca una cuenta por su id y recupera todos sus datos")
    void encuentraCuentaPorId() {
        Cuenta cuenta = guardarCuenta("1000000006", "Lucía Gómez");
        Long id = cuenta.getId();
        entityManager.flush();
        entityManager.clear();

        Optional<Cuenta> resultado = cuentaRepository.findById(id);

        assertTrue(resultado.isPresent());
        Cuenta cuentaEncontrada = resultado.orElseThrow();
        assertEquals(id, cuentaEncontrada.getId());
        assertEquals("1000000006", cuentaEncontrada.getNumero());
        assertEquals("Lucía Gómez", cuentaEncontrada.getTitular());
        assertEquals(new BigDecimal("100.00"), cuentaEncontrada.getSaldo());
        assertEquals(EstatusCuenta.ACTIVA, cuentaEncontrada.getEstatus());
    }

    @Test
    @DisplayName("Elimina una cuenta por su id")
    void eliminaCuentaPorId() {
        Cuenta cuenta = guardarCuenta("1000000007", "Pedro Díaz");
        Long id = cuenta.getId();
        entityManager.flush();
        entityManager.clear();

        cuentaRepository.deleteById(id);
        entityManager.flush();
        entityManager.clear();

        assertFalse(cuentaRepository.findById(id).isPresent());
    }

    @Test
    @DisplayName("Busca coincidencias parciales de titular sin distinguir mayúsculas")
    void encuentraCuentasPorTitularIgnorandoMayusculas() {
        guardarCuenta("1000000002", "Ana López");
        guardarCuenta("1000000003", "Mariana Ruiz");
        guardarCuenta("1000000004", "Bea Ruiz");

        List<Cuenta> resultados = cuentaRepository.findByTitularContainingIgnoreCase("ANA");

        assertEquals(2, resultados.size());
        assertTrue(resultados.stream().allMatch(cuenta -> cuenta.getTitular().toLowerCase().contains("ana")));
    }

    private Cuenta guardarCuenta(String numero, String titular) {
        return entityManager.persistAndFlush(
                new Cuenta(numero, titular, new BigDecimal("100.00")));
    }
}
