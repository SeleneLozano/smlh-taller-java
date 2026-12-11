package mx.taller.cuentas.resource;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.net.URI;

import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.config.JerseyConfig;
import mx.taller.cuentas.dto.BeneficiarioRequestDto;
import mx.taller.cuentas.exception.BeneficiarioNoEncontradoException;
import mx.taller.cuentas.exception.DatoInvalidoException;
import mx.taller.cuentas.exception.mapper.RecursoNoEncontradoExceptionMapper;
import mx.taller.cuentas.exception.mapper.ReglaNegocioExceptionMapper;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.service.BeneficiarioService;

@ExtendWith(MockitoExtension.class)
class BeneficiarioResourceTest {

    @Mock
    private BeneficiarioService beneficiarioService;

    @InjectMocks
    private BeneficiarioResource beneficiarioResource;

    @Test
    void crearResponde201ConLocation() {
        BeneficiarioRequestDto dto = new BeneficiarioRequestDto();
        dto.setAlias("Mama");
        dto.setNumeroCuentaDestino("0123456789");
        Beneficiario guardado = mock(Beneficiario.class);
        when(guardado.getId()).thenReturn(1L);
        when(beneficiarioService.crear("Mama", "0123456789")).thenReturn(guardado);

        Response response = beneficiarioResource.crear(dto);

        assertEquals(201, response.getStatus());
        assertEquals(URI.create("/beneficiarios/1"), response.getLocation());
        assertSame(guardado, response.getEntity());
    }

    @Test
    void actualizarResponde200() {
        BeneficiarioRequestDto dto = new BeneficiarioRequestDto();
        dto.setAlias("Papa");
        dto.setNumeroCuentaDestino("9876543210");
        Beneficiario actualizado = new Beneficiario("Papa", "9876543210");
        when(beneficiarioService.actualizar(1L, "Papa", "9876543210")).thenReturn(actualizado);

        Response response = beneficiarioResource.actualizar(1L, dto);

        assertEquals(200, response.getStatus());
        assertSame(actualizado, response.getEntity());
    }

    @Test
    void consultarResponde200() {
        Beneficiario existente = new Beneficiario("Mama", "0123456789");
        when(beneficiarioService.buscarPorId(1L)).thenReturn(existente);

        Response response = beneficiarioResource.consultar(1L);

        assertEquals(200, response.getStatus());
        assertSame(existente, response.getEntity());
    }

    @Test
    void numeroInvalidoSeMapeaA400() {
        BeneficiarioRequestDto dto = new BeneficiarioRequestDto();
        dto.setAlias("Mama");
        dto.setNumeroCuentaDestino("123");
        when(beneficiarioService.crear("Mama", "123"))
                .thenThrow(new DatoInvalidoException("La cuenta debe tener 10 digitos"));

        DatoInvalidoException error = assertThrows(DatoInvalidoException.class,
                () -> beneficiarioResource.crear(dto));

        assertEquals(400, new ReglaNegocioExceptionMapper().toResponse(error).getStatus());
    }

    @Test
    void consultarInexistenteSeMapeaA404() {
        when(beneficiarioService.buscarPorId(99L)).thenThrow(new BeneficiarioNoEncontradoException(99L));

        BeneficiarioNoEncontradoException error = assertThrows(BeneficiarioNoEncontradoException.class,
                () -> beneficiarioResource.consultar(99L));

        assertEquals(404, new RecursoNoEncontradoExceptionMapper().toResponse(error).getStatus());
    }

    @Test
    void cuerpoAusenteEsDatoInvalido() {
        assertThrows(DatoInvalidoException.class, () -> beneficiarioResource.crear(null));
        assertThrows(DatoInvalidoException.class, () -> beneficiarioResource.actualizar(1L, null));
    }

    @Test
    void eliminarResponde204() {
        assertEquals(204, beneficiarioResource.eliminar(1L).getStatus());
        verify(beneficiarioService).eliminar(1L);
    }

    @Test
    void recursoEstaRegistradoEnJersey() {
        assertTrue(new JerseyConfig().resourceConfig().isRegistered(BeneficiarioResource.class));
    }
}
