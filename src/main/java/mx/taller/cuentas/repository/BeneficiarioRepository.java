package mx.taller.cuentas.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import mx.taller.cuentas.model.Beneficiario;

public interface BeneficiarioRepository extends JpaRepository<Beneficiario, Long> {

    List<Beneficiario> findByAlias(String alias);
}
