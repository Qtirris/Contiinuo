package excepciones;

/**
 * Se lanza cuando el precio de venta es menor al precio mínimo permitido (costo + ganancia mínima).
 */
public class PrecioInvalidoException extends AppLabException {

    public PrecioInvalidoException(int precioMinimo) {
        super("Precio muy bajo. El mínimo es $" + String.format("%,d", precioMinimo).replace(',', '.'));
    }

    public PrecioInvalidoException(String mensaje) {
        super(mensaje);
    }
}
