package model;

import utils.RutInvalidoException;
import utils.Validador;

/**
 * Representa el RUT de una persona. Valida su formato y su dígito
 * verificador al momento de construirse; si no es válido, lanza una
 * excepción personalizada.
 *
 * Esta clase forma parte de Persona por composición.
 */
public class Rut {

    private int numero;
    private String digitoVerificador;

    /**
     * Construye un RUT a partir de un texto con formato "12345678-5".
     *
     * @param rutCompleto RUT en formato numero-dv
     * @throws RutInvalidoException si el formato o el dígito no son válidos
     */
    public Rut(String rutCompleto) throws RutInvalidoException {

        if (!Validador.textoValido(rutCompleto)) {
            throw new RutInvalidoException("El RUT no puede estar vacío.");
        }

        String limpio = rutCompleto.trim().replace(".", "").toUpperCase();

        if (!limpio.contains("-")) {
            throw new RutInvalidoException("El RUT debe tener el formato 12345678-5: " + rutCompleto);
        }

        String[] partes = limpio.split("-");

        if (partes.length != 2) {
            throw new RutInvalidoException("El RUT tiene un formato incorrecto: " + rutCompleto);
        }

        try {
            this.numero = Integer.parseInt(partes[0]);
        } catch (NumberFormatException e) {
            throw new RutInvalidoException("La parte numérica del RUT no es válida: " + rutCompleto);
        }

        this.digitoVerificador = partes[1];

        String esperado = Validador.calcularDigitoVerificador(this.numero);
        if (!esperado.equals(this.digitoVerificador)) {
            throw new RutInvalidoException("Dígito verificador incorrecto en el RUT " + rutCompleto
                    + " (se esperaba " + esperado + ").");
        }
    }

    public int getNumero() {
        return numero;
    }

    public String getDigitoVerificador() {
        return digitoVerificador;
    }

    @Override
    public String toString() {
        return numero + "-" + digitoVerificador;
    }
}
