package model;

/**
 * Superclase abstracta del dominio. Representa a cualquier persona
 * vinculada a la agencia (clientes, guías o proveedores).
 *
 * Aplica composición: contiene un objeto Rut y un objeto Direccion.
 * Implementa Registrable, pero deja mostrarDatos() a cargo de cada subclase.
 */
public abstract class Persona implements Registrable {

    private String nombre;
    private Rut rut;              // composición
    private Direccion direccion;  // composición

    public Persona(String nombre, Rut rut, Direccion direccion) {
        this.nombre = nombre;
        this.rut = rut;
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Rut getRut() {
        return rut;
    }

    public void setRut(Rut rut) {
        this.rut = rut;
    }

    public Direccion getDireccion() {
        return direccion;
    }

    public void setDireccion(Direccion direccion) {
        this.direccion = direccion;
    }

    /**
     * Implementación común del registro. Las subclases pueden reutilizarla.
     */
    @Override
    public void registrar() {
        System.out.println("Persona registrada en el sistema: " + nombre + " (" + rut + ")");
    }

    @Override
    public String toString() {
        return nombre + " | RUT: " + rut + " | Dirección: " + direccion;
    }
}