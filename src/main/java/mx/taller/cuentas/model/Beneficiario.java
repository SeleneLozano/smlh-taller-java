package mx.taller.cuentas.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import mx.taller.cuentas.exception.DatoInvalidoException;

@NoArgsConstructor(access = AccessLevel.PROTECTED)
@Getter
@Entity
@Table(name = "beneficiario")
public class Beneficiario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String alias;

    @Column(name = "numeroCuentaDestino", length = 10)
    private String numeroCuentaDestino;

    private boolean activo;

    public Beneficiario(String alias, String numeroCuentaDestino) {
        validarNumeroCuentaDestino(numeroCuentaDestino);
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
        this.activo = true;
    }

    public void actualizar(String alias, String numeroCuentaDestino) {
        validarNumeroCuentaDestino(numeroCuentaDestino);
        this.alias = alias;
        this.numeroCuentaDestino = numeroCuentaDestino;
    }

    public static void validarNumeroCuentaDestino(String numeroCuentaDestino) {
        if (numeroCuentaDestino == null || !numeroCuentaDestino.matches("\\d{10}")) {
            throw new DatoInvalidoException("El número de cuenta destino debe tener exactamente 10 dígitos");
        }
    }

}
