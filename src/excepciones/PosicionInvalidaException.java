package excepciones;

/**
 * Se lanza cuando una fila o columna está fuera de la cuadrícula o corresponde a una casilla libre.
 */
public class PosicionInvalidaException extends AppLabException {

    public PosicionInvalidaException(int fila, int columna) {
        super("La casilla (" + fila + ", " + columna + ") está libre.");
    }

    public PosicionInvalidaException(String mensaje) {
        super(mensaje);
    }
}
