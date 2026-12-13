package excepciones;

/**
 * Se lanza al intentar cerrar una factura sin ningún ítem agregado.
 */
public class FacturaVaciaException extends AppLabException {

    public FacturaVaciaException() {
        super("Agregue al menos un producto.");
    }

    public FacturaVaciaException(String mensaje) {
        super(mensaje);
    }
}
