package excepciones;

/**
 * 
 * @author Grupo 5
 */
public abstract class ComunicacionException extends QuickDeliveryException {

    protected ComunicacionException(String mensaje) {
        super("COMUNICACION", mensaje);
    }

    protected ComunicacionException(String mensaje, Throwable causa) {
        super("COMUNICACION", mensaje, causa);
    }
}
