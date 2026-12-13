package excepciones;

/**
 * Se lanza cuando un dato ingresado está fuera de rango, vacío o contiene caracteres no permitidos.
 */
public class DatoInvalidoException extends AppLabException {

    public DatoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
