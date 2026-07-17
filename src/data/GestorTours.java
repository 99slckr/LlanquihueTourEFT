package data;

import java.util.ArrayList;

import model.Tour;
import utils.LectorArchivos;

/**
 * Gestiona el catálogo de tours cargado desde archivo.
 */
public class GestorTours {

    private ArrayList<Tour> tours;

    public GestorTours() {
        this.tours = new ArrayList<>();
    }

    public void cargarDesdeArchivo(String ruta) {
        tours = LectorArchivos.leerTours(ruta);
    }

    public ArrayList<Tour> getTours() {
        return tours;
    }

    public int getTotal() {
        return tours.size();
    }

    /**
     * Devuelve el tour ubicado en una posición de la lista.
     */
    public Tour obtener(int indice) {
        if (indice >= 0 && indice < tours.size()) {
            return tours.get(indice);
        }
        return null;
    }

    /**
     * Filtra los tours según su tipo (gastronómico, lacustre, cultural).
     */
    public ArrayList<Tour> filtrarPorTipo(String tipo) {
        ArrayList<Tour> resultado = new ArrayList<>();
        for (Tour t : tours) {
            if (t.getTipo().equalsIgnoreCase(tipo)) {
                resultado.add(t);
            }
        }
        return resultado;
    }
}