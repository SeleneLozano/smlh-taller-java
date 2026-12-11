package mx.taller.cuentas.exception;

public class BeneficiarioNoEncontradoException extends RuntimeException {
    public BeneficiarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
