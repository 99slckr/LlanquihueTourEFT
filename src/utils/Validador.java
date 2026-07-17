package utils;

/**
 * Clase utilitaria con validaciones básicas del sistema.
 * Todos sus métodos son estáticos, por lo que no requiere instanciarse.
 */
public class Validador {

    /**
     * Verifica que un texto no sea nulo ni esté vacío.
     */
    public static boolean textoValido(String texto) {
        return texto != null && !texto.trim().isEmpty();
    }

    /**
     * Sobrecarga del método anterior: además de no estar vacío, exige un
     * largo mínimo.
     */
    public static boolean textoValido(String texto, int largoMinimo) {
        return textoValido(texto) && texto.trim().length() >= largoMinimo;
    }

    /**
     * Valida de forma simple que un email contenga arroba y punto.
     */
    public static boolean emailValido(String email) {
        return textoValido(email) && email.contains("@") && email.contains(".");
    }

    /**
     * Calcula el dígito verificador de un RUT con el algoritmo módulo 11.
     *
     * @param numero parte numérica del RUT (sin puntos ni dígito verificador)
     * @return el dígito verificador como texto ("0"-"9" o "K")
     */
    public static String calcularDigitoVerificador(int numero) {
        int suma = 0;
        int multiplicador = 2;

        while (numero > 0) {
            suma += (numero % 10) * multiplicador;
            numero /= 10;
            multiplicador = (multiplicador == 7) ? 2 : multiplicador + 1;
        }

        int resto = 11 - (suma % 11);

        if (resto == 11) {
            return "0";
        } else if (resto == 10) {
            return "K";
        } else {
            return String.valueOf(resto);
        }
    }
}
