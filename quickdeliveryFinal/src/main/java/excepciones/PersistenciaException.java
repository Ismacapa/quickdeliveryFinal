package excepciones;

/**
 * 
 * @author Grupo 5
 */
public class PersistenciaException extends QuickDeliveryException {

    public PersistenciaException(String mensaje) {
        super("PERSISTENCIA", mensaje);
    }

    public PersistenciaException(String mensaje, Throwable causa) {
        super("PERSISTENCIA", mensaje, causa);
    }
}
