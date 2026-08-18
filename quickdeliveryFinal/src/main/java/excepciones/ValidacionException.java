package excepciones;

/**
 * 
 * @author Katia
 */
public class ValidacionException extends QuickDeliveryException {

    public ValidacionException(String mensaje) {
        super("VALIDACION", mensaje);
    }
}
