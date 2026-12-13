package excepciones;

/**
 * Excepción base del proyecto AppLab / Contiinuo.
 * La interfaz gráfica atrapa esta clase para mostrar cualquier error de negocio o persistencia.
 */
public class AppLabException extends Exception {

    public AppLabException(String mensaje) {
        super(mensaje);
    }

    public AppLabException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
