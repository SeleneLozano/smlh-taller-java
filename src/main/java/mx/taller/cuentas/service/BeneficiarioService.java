package mx.taller.cuentas.service;

import java.util.List;

import mx.taller.cuentas.model.Beneficiario;

public interface BeneficiarioService {

    Beneficiario crear(String alias, String numeroCuentaDestino);

    Beneficiario buscarPorId(Long id);

    List<Beneficiario> listar();

    Beneficiario actualizar(Long id, String alias, String numeroCuentaDestino);

    void eliminar(Long id);
}
