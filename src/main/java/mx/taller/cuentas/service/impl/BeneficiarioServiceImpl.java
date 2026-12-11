package mx.taller.cuentas.service.impl;

import java.util.List;

import org.springframework.stereotype.Service;

import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.repository.BeneficiarioRepository;
import mx.taller.cuentas.service.BeneficiarioService;

@Service
public class BeneficiarioServiceImpl implements BeneficiarioService {

    private final BeneficiarioRepository beneficiarioRepository;

    public BeneficiarioServiceImpl(BeneficiarioRepository beneficiarioRepository) {
        this.beneficiarioRepository = beneficiarioRepository;
    }

    @Override
    public Beneficiario crear(String alias, String numeroCuentaDestino) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Beneficiario buscarPorId(Long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public List<Beneficiario> listar() {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public Beneficiario actualizar(Long id, String alias, String numeroCuentaDestino) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }

    @Override
    public void eliminar(Long id) {
        throw new UnsupportedOperationException("Pendiente de implementar");
    }
}
