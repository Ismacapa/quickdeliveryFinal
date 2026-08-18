package excepciones;

/**
 * 
 * @author Grupo 5
 */
public class ConexionPerdidaException extends ComunicacionException {

    public ConexionPerdidaException(String mensaje) {
        super(mensaje);
    }

    public ConexionPerdidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
