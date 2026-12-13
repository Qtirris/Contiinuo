package excepciones;

/**
 * Se lanza cuando ocurre un error de entrada/salida al leer o guardar archivos de datos.
 */
public class PersistenciaException extends AppLabException {

    public PersistenciaException(String mensaje) {
        super(mensaje);
    }

    public PersistenciaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
