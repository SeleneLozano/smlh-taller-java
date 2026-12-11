package mx.taller.cuentas.repository;

import java.util.List;
import java.util.Optional;

import mx.taller.cuentas.model.Cuenta;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio JPA para las cuentas.
 */
public interface CuentaRepository extends JpaRepository<Cuenta, Long> {

    Optional<Cuenta> findByNumero(String numero);

    List<Cuenta> findByTitularContainingIgnoreCase(String titular);

}
