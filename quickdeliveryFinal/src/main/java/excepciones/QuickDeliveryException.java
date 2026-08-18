package excepciones;

/**
 * 
 * @author Grupo 5
 */
public abstract class QuickDeliveryException extends Exception {

    private final String codigoError;

    protected QuickDeliveryException(String codigoError, String mensaje) {
        super(mensaje);
        this.codigoError = codigoError;
    }

    protected QuickDeliveryException(String codigoError, String mensaje, Throwable causa) {
        super(mensaje, causa);
        this.codigoError = codigoError;
    }

    /**
     * Codigo corto que identifica el tipo de error (ej: "VALIDACION",
     * "DUPLICADO", "NO_ENCONTRADO", "AUTENTICACION", "PERSISTENCIA",
     * "COMUNICACION"). Util para registrar el error en los logs del
     * sistema (archivo y base de datos) de forma consistente.
     */
    public String getCodigoError() {
        return codigoError;
    }

    @Override
    public String toString() {
        return "[" + codigoError + "] " + getMessage();
    }
}
