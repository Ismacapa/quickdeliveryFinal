package excepciones;

/**
 * 
 * @author Katia
 */
public class RegistroNoEncontradoException extends QuickDeliveryException {

    public RegistroNoEncontradoException(String mensaje) {
        super("NO_ENCONTRADO", mensaje);
    }
}
