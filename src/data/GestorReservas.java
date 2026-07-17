package data;

import java.util.Stack;

import model.Reserva;

/**
 * Gestiona las reservas mediante una pila (Stack).
 *
 * Se usa una pila porque permite deshacer la última reserva registrada
 * (comportamiento LIFO: el último en entrar es el primero en salir).
 */
public class GestorReservas {

    private Stack<Reserva> reservas;

    public GestorReservas() {
        this.reservas = new Stack<>();
    }

    /**
     * Agrega una reserva al tope de la pila.
     */
    public void registrar(Reserva reserva) {
        reservas.push(reserva);
    }

    /**
     * Elimina y devuelve la última reserva registrada.
     *
     * @return la reserva anulada, o null si no hay reservas
     */
    public Reserva anularUltima() {
        if (reservas.isEmpty()) {
            return null;
        }
        return reservas.pop();
    }

    public boolean estaVacio() {
        return reservas.isEmpty();
    }

    public int getTotal() {
        return reservas.size();
    }

    public Stack<Reserva> getReservas() {
        return reservas;
    }

    /**
     * Calcula la suma de los totales de todas las reservas vigentes.
     */
    public double calcularVentaTotal() {
        double total = 0;
        for (Reserva r : reservas) {
            total += r.getTotal();
        }
        return total;
    }
}