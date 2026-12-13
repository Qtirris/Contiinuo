package excepciones;

/**
 * Se lanza cuando la cantidad solicitada supera el stock disponible de un producto.
 */
public class StockInsuficienteException extends AppLabException {

    public StockInsuficienteException(String producto, int disponible) {
        super("Stock insuficiente de " + producto + ". Disponibles: " + disponible);
    }

    public StockInsuficienteException(String mensaje) {
        super(mensaje);
    }
}
