package excepciones;

/**
 * Se lanza cuando una línea de un archivo de datos tiene formato inválido o columnas faltantes.
 */
public class ArchivoCorruptoException extends AppLabException {

    public ArchivoCorruptoException(int numeroLinea, String detalle) {
        super("Línea " + numeroLinea + ": " + detalle);
    }

    public ArchivoCorruptoException(String mensaje) {
        super(mensaje);
    }
}
