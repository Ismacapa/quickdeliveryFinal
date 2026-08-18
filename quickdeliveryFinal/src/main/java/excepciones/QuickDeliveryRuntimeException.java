package excepciones;

/**
 * 
 * @author Grupo 5
 */
public class QuickDeliveryRuntimeException extends RuntimeException {

    public QuickDeliveryRuntimeException(String mensaje) {
        super(mensaje);
    }

    public QuickDeliveryRuntimeException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
