package model;

/**
 * Representa la reserva de un tour por parte de un cliente.
 * Aplica composición: contiene un Cliente y un Tour.
 */
public class Reserva {

    private static int contador = 0;

    private int codigo;
    private Cliente cliente;      // composición
    private Tour tour;            // composición
    private int cantidadPersonas;

    public Reserva(Cliente cliente, Tour tour, int cantidadPersonas) {
        contador++;
        this.codigo = contador;
        this.cliente = cliente;
        this.tour = tour;
        this.cantidadPersonas = cantidadPersonas;
    }

    public int getCodigo() {
        return codigo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public Tour getTour() {
        return tour;
    }

    public int getCantidadPersonas() {
        return cantidadPersonas;
    }

    public void setCantidadPersonas(int cantidadPersonas) {
        this.cantidadPersonas = cantidadPersonas;
    }

    /**
     * Calcula el total de la reserva reutilizando la sobrecarga de Tour.
     */
    public double getTotal() {
        return tour.calcularPrecio(cantidadPersonas);
    }

    @Override
    public String toString() {
        return "Reserva #" + codigo + " | Cliente: " + cliente.getNombre()
                + " | Tour: " + tour.getNombre()
                + " | Personas: " + cantidadPersonas
                + " | Total: $" + String.format("%.0f", getTotal());
    }
}