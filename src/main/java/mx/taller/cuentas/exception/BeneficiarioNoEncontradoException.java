package mx.taller.cuentas.exception;

public class BeneficiarioNoEncontradoException extends RecursoNoEncontradoException {
    public BeneficiarioNoEncontradoException(Long id) {
        super("No existe el beneficiario con id " + id);
    }

    public BeneficiarioNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
