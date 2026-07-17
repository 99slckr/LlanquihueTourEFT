package app;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import data.GestorPersonas;
import data.GestorReservas;
import data.GestorTours;
import model.Cliente;
import model.Persona;
import model.Registrable;
import model.Reserva;
import model.Tour;

/**
 * Punto de entrada del prototipo de gestión de Llanquihue Tour.
 * Presenta un menú por consola que permite consultar personas y tours
 * cargados desde archivos, y gestionar reservas.
 */
public class Main {

    private static final String RUTA_PERSONAS = "resources/personas.txt";
    private static final String RUTA_TOURS = "resources/tours.txt";

    private static GestorPersonas gestorPersonas = new GestorPersonas();
    private static GestorTours gestorTours = new GestorTours();
    private static GestorReservas gestorReservas = new GestorReservas();
    private static Scanner entrada = new Scanner(System.in);

    public static void main(String[] args) {

        System.out.println("=== LLANQUIHUE TOUR - Cargando datos desde archivos ===");
        gestorPersonas.cargarDesdeArchivo(RUTA_PERSONAS);
        gestorTours.cargarDesdeArchivo(RUTA_TOURS);
        System.out.println("Personas cargadas: " + gestorPersonas.getTotal());
        System.out.println("Tours cargados: " + gestorTours.getTotal());

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            String opcion = entrada.nextLine().trim();

            switch (opcion) {
                case "1": listarPersonas(); break;
                case "2": buscarPorRut(); break;
                case "3": filtrarPorCiudad(); break;
                case "4": verEstadisticas(); break;
                case "5": listarTours(); break;
                case "6": filtrarTours(); break;
                case "7": registrarReserva(); break;
                case "8": anularReserva(); break;
                case "9": registrarTodo(); break;
                case "0": salir = true; break;
                default:
                    System.out.println("Opción no válida.");
            }
        }

        System.out.println("\nSistema finalizado. ¡Hasta pronto!");
    }

    private static void mostrarMenu() {
        System.out.println("\n========== MENÚ PRINCIPAL ==========");
        System.out.println("1. Listar todas las personas");
        System.out.println("2. Buscar persona por RUT");
        System.out.println("3. Filtrar personas por ciudad");
        System.out.println("4. Ver estadísticas por tipo");
        System.out.println("5. Ver catálogo de tours");
        System.out.println("6. Filtrar tours por tipo");
        System.out.println("7. Registrar una reserva");
        System.out.println("8. Anular última reserva");
        System.out.println("9. Registrar todas las entidades (lista polimórfica)");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");
    }

    /**
     * Recorre la colección e invoca mostrarDatos() de forma polimórfica.
     */
    private static void listarPersonas() {
        System.out.println("\n--- PERSONAS REGISTRADAS ---");
        for (Persona p : gestorPersonas.getPersonas()) {
            System.out.println(p.mostrarDatos());
        }
    }

    private static void buscarPorRut() {
        System.out.print("Ingrese el RUT (ej: 12345678-5): ");
        String rut = entrada.nextLine().trim();

        Persona encontrada = gestorPersonas.buscarPorRut(rut);

        if (encontrada != null) {
            System.out.println("Persona encontrada:");
            System.out.println(encontrada.toString());
        } else {
            System.out.println("No existe ninguna persona con ese RUT.");
        }
    }

    private static void filtrarPorCiudad() {
        System.out.print("Ingrese la ciudad: ");
        String ciudad = entrada.nextLine().trim();

        ArrayList<Persona> resultado = gestorPersonas.filtrarPorCiudad(ciudad);

        if (resultado.isEmpty()) {
            System.out.println("No hay personas registradas en esa ciudad.");
        } else {
            System.out.println("\n--- PERSONAS EN " + ciudad.toUpperCase() + " ---");
            for (Persona p : resultado) {
                System.out.println(p.mostrarDatos());
            }
        }
    }

    private static void verEstadisticas() {
        System.out.println("\n--- ESTADÍSTICAS POR TIPO ---");
        System.out.println(gestorPersonas.generarEstadisticas());
    }

    private static void listarTours() {
        System.out.println("\n--- CATÁLOGO DE TOURS ---");
        ArrayList<Tour> tours = gestorTours.getTours();
        for (int i = 0; i < tours.size(); i++) {
            System.out.println((i + 1) + ". " + tours.get(i).mostrarDatos());
        }
    }

    private static void filtrarTours() {
        System.out.print("Ingrese el tipo (Gastronomico / Lacustre / Cultural): ");
        String tipo = entrada.nextLine().trim();

        ArrayList<Tour> resultado = gestorTours.filtrarPorTipo(tipo);

        if (resultado.isEmpty()) {
            System.out.println("No hay tours de ese tipo.");
        } else {
            System.out.println("\n--- TOURS DE TIPO " + tipo.toUpperCase() + " ---");
            for (Tour t : resultado) {
                System.out.println(t.mostrarDatos());
            }
        }
    }

    /**
     * Registra una reserva asociando un cliente y un tour, y la guarda
     * en la pila de reservas.
     */
    private static void registrarReserva() {
        ArrayList<Cliente> clientes = gestorPersonas.obtenerClientes();

        if (clientes.isEmpty() || gestorTours.getTotal() == 0) {
            System.out.println("No hay clientes o tours disponibles.");
            return;
        }

        System.out.println("\n--- CLIENTES DISPONIBLES ---");
        for (int i = 0; i < clientes.size(); i++) {
            System.out.println((i + 1) + ". " + clientes.get(i).getNombre());
        }
        System.out.print("Seleccione el cliente (número): ");
        int indiceCliente = leerEntero() - 1;

        if (indiceCliente < 0 || indiceCliente >= clientes.size()) {
            System.out.println("Cliente no válido.");
            return;
        }

        listarTours();
        System.out.print("Seleccione el tour (número): ");
        int indiceTour = leerEntero() - 1;

        Tour tour = gestorTours.obtener(indiceTour);
        if (tour == null) {
            System.out.println("Tour no válido.");
            return;
        }

        System.out.print("Cantidad de personas: ");
        int cantidad = leerEntero();
        if (cantidad <= 0) {
            System.out.println("Cantidad no válida.");
            return;
        }

        Reserva reserva = new Reserva(clientes.get(indiceCliente), tour, cantidad);
        gestorReservas.registrar(reserva);

        System.out.println("\nReserva registrada correctamente:");
        System.out.println(reserva);
        if (cantidad >= 4) {
            System.out.println("(Se aplicó 10% de descuento por grupo de 4 o más personas.)");
        }
        System.out.println("Venta total acumulada: $"
                + String.format("%.0f", gestorReservas.calcularVentaTotal()));
    }

    /**
     * Anula la última reserva registrada usando la pila (LIFO).
     */
    private static void anularReserva() {
        if (gestorReservas.estaVacio()) {
            System.out.println("No hay reservas para anular.");
            return;
        }

        Reserva anulada = gestorReservas.anularUltima();
        System.out.println("Reserva anulada: " + anulada);
        System.out.println("Reservas vigentes: " + gestorReservas.getTotal());
    }

    /**
     * Arma una lista polimórfica con personas y tours (todos son Registrable)
     * e invoca registrar() sobre cada uno.
     */
    private static void registrarTodo() {
        List<Registrable> registrables = new ArrayList<>();
        registrables.addAll(gestorPersonas.getPersonas());
        registrables.addAll(gestorTours.getTours());

        System.out.println("\n--- REGISTRO DE TODAS LAS ENTIDADES ---");
        for (Registrable r : registrables) {
            r.registrar();
        }
        System.out.println("Entidades registradas: " + registrables.size());
    }

    /**
     * Lee un número entero desde consola de forma segura.
     */
    private static int leerEntero() {
        try {
            return Integer.parseInt(entrada.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
