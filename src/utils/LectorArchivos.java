package utils;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;

import model.Cliente;
import model.Direccion;
import model.Guia;
import model.Persona;
import model.Proveedor;
import model.Rut;
import model.Tour;

/**
 * Clase utilitaria encargada de leer los archivos .txt de datos y
 * convertir cada línea en objetos del dominio.
 *
 * Los datos se separan con punto y coma (;). Las líneas inválidas se
 * informan por consola y se descartan, sin detener la carga.
 */
public class LectorArchivos {

    /**
     * Lee el archivo de personas y construye la lista correspondiente.
     *
     * Formato esperado por línea:
     * tipo;nombre;rut;calle;ciudad;region;extra1;extra2
     *
     * @param ruta ruta del archivo .txt
     * @return lista de personas cargadas correctamente
     */
    public static ArrayList<Persona> leerPersonas(String ruta) {

        ArrayList<Persona> personas = new ArrayList<>();
        int numeroLinea = 0;

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {

            String linea;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (!Validador.textoValido(linea)) {
                    continue;   // se ignoran las líneas en blanco
                }

                String[] datos = linea.split(";");

                if (datos.length != 8) {
                    System.out.println("Línea " + numeroLinea + " descartada: cantidad de campos incorrecta.");
                    continue;
                }

                try {
                    Persona persona = construirPersona(datos);
                    if (persona != null) {
                        personas.add(persona);
                    } else {
                        System.out.println("Línea " + numeroLinea + " descartada: tipo desconocido (" + datos[0] + ").");
                    }
                } catch (RutInvalidoException e) {
                    System.out.println("Línea " + numeroLinea + " descartada: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Línea " + numeroLinea + " descartada: dato numérico inválido.");
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo de personas: " + e.getMessage());
        }

        return personas;
    }

    /**
     * Construye la persona concreta según el tipo indicado en la primera columna.
     */
    private static Persona construirPersona(String[] datos) throws RutInvalidoException {

        String tipo = datos[0].trim();
        String nombre = datos[1].trim();
        Rut rut = new Rut(datos[2].trim());
        Direccion direccion = new Direccion(datos[3].trim(), datos[4].trim(), datos[5].trim());
        String extra1 = datos[6].trim();
        String extra2 = datos[7].trim();

        switch (tipo) {
            case "Cliente":
                return new Cliente(nombre, rut, direccion, extra1, extra2);
            case "Guia":
                return new Guia(nombre, rut, direccion, extra1, Integer.parseInt(extra2));
            case "Proveedor":
                return new Proveedor(nombre, rut, direccion, extra1, extra2);
            default:
                return null;
        }
    }

    /**
     * Lee el archivo de tours y construye la lista correspondiente.
     *
     * Formato esperado por línea: nombre;tipo;precio;duracionHoras
     */
    public static ArrayList<Tour> leerTours(String ruta) {

        ArrayList<Tour> tours = new ArrayList<>();
        int numeroLinea = 0;

        try (BufferedReader lector = new BufferedReader(new FileReader(ruta))) {

            String linea;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;

                if (!Validador.textoValido(linea)) {
                    continue;
                }

                String[] datos = linea.split(";");

                if (datos.length != 4) {
                    System.out.println("Línea " + numeroLinea + " descartada: cantidad de campos incorrecta.");
                    continue;
                }

                try {
                    tours.add(new Tour(
                            datos[0].trim(),
                            datos[1].trim(),
                            Double.parseDouble(datos[2].trim()),
                            Integer.parseInt(datos[3].trim())));
                } catch (NumberFormatException e) {
                    System.out.println("Línea " + numeroLinea + " descartada: dato numérico inválido.");
                }
            }

        } catch (IOException e) {
            System.out.println("No se pudo leer el archivo de tours: " + e.getMessage());
        }

        return tours;
    }
}