package exceptions;

/**
 * Excepción personalizada.
 */
public class RutInvalidoException extends Exception
{
    /**
     * Constructor de la excepción.
     */
    public RutInvalidoException(String mensaje) {

        super(mensaje);
    }
}
