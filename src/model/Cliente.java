package model;

/**
 * Cliente de la agencia. Hereda de Persona y agrega sus datos propios.
 */
public class Cliente extends Persona {

    private String email;
    private String categoria;   // Ej.: "Frecuente", "Nuevo"

    public Cliente(String nombre, Rut rut, Direccion direccion, String email, String categoria) {
        super(nombre, rut, direccion);
        this.email = email;
        this.categoria = categoria;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String mostrarDatos() {
        return "CLIENTE   | " + getNombre() + " | RUT: " + getRut()
                + " | Email: " + email + " | Categoría: " + categoria;
    }

    @Override
    public String toString() {
        return "Cliente{" + super.toString() + " | Email: " + email + " | Categoría: " + categoria + "}";
    }
}
