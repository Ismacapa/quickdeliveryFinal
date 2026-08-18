package excepciones;

/**
 * 
 * @author Katia
 */
public class RegistroDuplicadoException extends QuickDeliveryException {

    public RegistroDuplicadoException(String mensaje) {
        super("DUPLICADO", mensaje);
    }
}
