package excepciones;

/**
 * Se lanza cuando no se encuentra un producto por su nombre o ID.
 */
public class ProductoNoEncontradoException extends AppLabException {

    public ProductoNoEncontradoException() {
        super("Ese producto no existe.");
    }

    public ProductoNoEncontradoException(String mensaje) {
        super(mensaje);
    }
}
