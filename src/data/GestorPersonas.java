package data;

import java.util.ArrayList;
import java.util.HashMap;

import model.Cliente;
import model.Guia;
import model.Persona;
import model.Proveedor;
import utils.LectorArchivos;

/**
 * Gestiona la colección de personas del sistema.
 *
 * Utiliza dos estructuras complementarias:
 * - ArrayList: mantiene el orden de carga y permite recorrer la colección.
 * - HashMap: permite buscar una persona por su RUT de forma directa.
 */
public class GestorPersonas {

    private ArrayList<Persona> personas;
    private HashMap<String, Persona> indicePorRut;

    public GestorPersonas() {
        this.personas = new ArrayList<>();
        this.indicePorRut = new HashMap<>();
    }

    /**
     * Carga las personas desde el archivo indicado y arma el índice por RUT.
     */
    public void cargarDesdeArchivo(String ruta) {
        personas = LectorArchivos.leerPersonas(ruta);

        indicePorRut.clear();
        for (Persona p : personas) {
            indicePorRut.put(p.getRut().toString(), p);
        }
    }

    public void agregar(Persona persona) {
        personas.add(persona);
        indicePorRut.put(persona.getRut().toString(), persona);
    }

    public ArrayList<Persona> getPersonas() {
        return personas;
    }

    public int getTotal() {
        return personas.size();
    }

    /**
     * Busca una persona por su RUT usando el HashMap (búsqueda directa).
     *
     * @return la persona encontrada, o null si no existe
     */
    public Persona buscarPorRut(String rut) {
        return indicePorRut.get(rut);
    }

    /**
     * Filtra las personas por ciudad recorriendo la colección.
     */
    public ArrayList<Persona> filtrarPorCiudad(String ciudad) {
        ArrayList<Persona> resultado = new ArrayList<>();
        for (Persona p : personas) {
            if (p.getDireccion().getCiudad().equalsIgnoreCase(ciudad)) {
                resultado.add(p);
            }
        }
        return resultado;
    }

    /**
     * Devuelve solo los clientes, usando instanceof para validar el tipo.
     */
    public ArrayList<Cliente> obtenerClientes() {
        ArrayList<Cliente> clientes = new ArrayList<>();
        for (Persona p : personas) {
            if (p instanceof Cliente) {
                clientes.add((Cliente) p);
            }
        }
        return clientes;
    }

    /**
     * Recorre la colección y clasifica cada persona con instanceof,
     * generando un resumen por tipo.
     */
    public String generarEstadisticas() {
        int clientes = 0;
        int guias = 0;
        int proveedores = 0;
        int experienciaTotal = 0;

        for (Persona p : personas) {
            if (p instanceof Cliente) {
                clientes++;
            } else if (p instanceof Guia) {
                guias++;
                Guia g = (Guia) p;                      // casting
                experienciaTotal += g.getAniosExperiencia();
            } else if (p instanceof Proveedor) {
                proveedores++;
            }
        }

        return "Clientes: " + clientes + "\n"
                + "Guías: " + guias + " (experiencia acumulada: " + experienciaTotal + " años)\n"
                + "Proveedores: " + proveedores + "\n"
                + "Total de personas: " + personas.size();
    }
}