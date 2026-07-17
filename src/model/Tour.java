package model;

/**
 * Representa un tour ofrecido por la agencia.
 * Implementa Registrable, por lo que puede gestionarse junto a las personas
 * en una misma colección polimórfica.
 */
public class Tour implements Registrable {

    private String nombre;
    private String tipo;          // Ej.: "Gastronomico", "Lacustre", "Cultural"
    private double precio;        // Precio por persona en CLP
    private int duracionHoras;

    public Tour(String nombre, String tipo, double precio, int duracionHoras) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.precio = precio;
        this.duracionHoras = duracionHoras;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    public int getDuracionHoras() {
        return duracionHoras;
    }

    public void setDuracionHoras(int duracionHoras) {
        this.duracionHoras = duracionHoras;
    }

    /**
     * Calcula el precio del tour para una persona.
     */
    public double calcularPrecio() {
        return precio;
    }

    /**
     * Sobrecarga: calcula el precio total para varias personas, aplicando
     * un 10% de descuento a partir de 4 pasajeros.
     */
    public double calcularPrecio(int cantidadPersonas) {
        double total = precio * cantidadPersonas;
        if (cantidadPersonas >= 4) {
            total = total * 0.9;
        }
        return total;
    }

    @Override
    public void registrar() {
        System.out.println("Tour registrado en el catálogo: " + nombre);
    }

    @Override
    public String mostrarDatos() {
        return "TOUR      | " + nombre + " | Tipo: " + tipo
                + " | Precio: $" + String.format("%.0f", precio)
                + " | Duración: " + duracionHoras + " horas";
    }

    @Override
    public String toString() {
        return "Tour{nombre='" + nombre + "', tipo='" + tipo + "', precio=" + precio
                + ", duracionHoras=" + duracionHoras + "}";
    }
}
