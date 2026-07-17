package utils;

/**
 * Excepción personalizada que se lanza cuando un RUT no cumple el formato
 * esperado o su dígito verificador no es correcto.
 */
public class RutInvalidoException extends Exception {

    public RutInvalidoException(String mensaje) {
        super(mensaje);
    }
}
