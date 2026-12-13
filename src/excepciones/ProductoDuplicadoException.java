package excepciones;

/**
 * Se lanza al intentar registrar un producto cuyo nombre ya existe en el inventario.
 */
public class ProductoDuplicadoException extends AppLabException {

    public ProductoDuplicadoException() {
        super("Ya existe un producto con ese nombre.");
    }

    public ProductoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}
