package excepciones;

/**
 * 
 * @author Grupo 5
 */
public class AutenticacionException extends QuickDeliveryException {

    public AutenticacionException(String mensaje) {
        super("AUTENTICACION", mensaje);
    }
}
