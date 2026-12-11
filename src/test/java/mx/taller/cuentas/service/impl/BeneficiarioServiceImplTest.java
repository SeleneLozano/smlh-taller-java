package mx.taller.cuentas.service.impl;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.never;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import mx.taller.cuentas.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.repository.BeneficiarioRepository;

@ExtendWith(MockitoExtension.class)
class BeneficiarioServiceImplTest {

    @Mock
    private BeneficiarioRepository beneficiarioRepository;

    @InjectMocks
    private BeneficiarioServiceImpl beneficiarioService;

    @Test
    void crearGuardaBeneficiarioActivo() {
        when(beneficiarioRepository.save(any(Beneficiario.class)))
                .thenAnswer(invocacion -> invocacion.getArgument(0));

        Beneficiario creado = beneficiarioService.crear("Mama", "0123456789");

        assertEquals("Mama", creado.getAlias());
        assertEquals("0123456789", creado.getNumeroCuentaDestino());
        assertTrue(creado.isActivo());
        verify(beneficiarioRepository).save(creado);
    }

    @ParameterizedTest
    @NullSource
    @ValueSource(strings = {"", "123456789", "12345678901", "123456789a", " 123456789"})
    void crearNumeroInvalidoNoGuarda(String numero) {
        assertThrows(DatoInvalidoException.class,
                () -> beneficiarioService.crear("Mama", numero));
        verifyNoInteractions(beneficiarioRepository);
    }

    @Test
    void buscarPorIdDevuelveBeneficiario() {
        Beneficiario existente = new Beneficiario("Mama", "0123456789");
        when(beneficiarioRepository.findById(1L)).thenReturn(Optional.of(existente));

        assertSame(existente, beneficiarioService.buscarPorId(1L));
    }

    @Test
    void buscarPorIdInexistenteLanzaNoEncontrado() {
        when(beneficiarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BeneficiarioNoEncontradoException.class,
                () -> beneficiarioService.buscarPorId(99L));
    }

    @Test
    void listarDevuelveBeneficiarios() {
        List<Beneficiario> existentes = List.of(new Beneficiario("Mama", "0123456789"));
        when(beneficiarioRepository.findAll()).thenReturn(existentes);

        assertSame(existentes, beneficiarioService.listar());
    }

    @Test
    void actualizarModificaYGuarda() {
        Beneficiario existente = new Beneficiario("Mama", "0123456789");
        when(beneficiarioRepository.findById(1L)).thenReturn(Optional.of(existente));
        when(beneficiarioRepository.save(existente)).thenReturn(existente);

        assertSame(existente, beneficiarioService.actualizar(1L, "Papa", "9876543210"));
        assertEquals("Papa", existente.getAlias());
        assertEquals("9876543210", existente.getNumeroCuentaDestino());
        assertTrue(existente.isActivo());
    }

    @Test
    void actualizarNumeroInvalidoNoConsultaNiGuarda() {
        assertThrows(DatoInvalidoException.class,
                () -> beneficiarioService.actualizar(1L, "Papa", "123"));
        verifyNoInteractions(beneficiarioRepository);
    }

    @Test
    void eliminarBorraBeneficiarioExistente() {
        when(beneficiarioRepository.findById(1L))
                .thenReturn(Optional.of(new Beneficiario("Mama", "0123456789")));

        beneficiarioService.eliminar(1L);

        verify(beneficiarioRepository).deleteById(1L);
    }

    @Test
    void actualizarInexistenteNoGuarda() {
        when(beneficiarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BeneficiarioNoEncontradoException.class,
                () -> beneficiarioService.actualizar(99L, "Papa", "9876543210"));
        verify(beneficiarioRepository, never()).save(any(Beneficiario.class));
    }

    @Test
    void eliminarInexistenteNoBorra() {
        when(beneficiarioRepository.findById(99L)).thenReturn(Optional.empty());

        assertThrows(BeneficiarioNoEncontradoException.class, () -> beneficiarioService.eliminar(99L));
        verify(beneficiarioRepository, never()).deleteById(anyLong());
    }
}
