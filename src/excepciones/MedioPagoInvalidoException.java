package excepciones;

/**
 * Se lanza cuando el medio de pago no corresponde a efectivo ni transferencia.
 */
public class MedioPagoInvalidoException extends AppLabException {

    public MedioPagoInvalidoException() {
        super("Solo se acepta efectivo o transferencia.");
    }

    public MedioPagoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
