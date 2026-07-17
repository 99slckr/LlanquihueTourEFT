package model;

/**
 * Proveedor externo que presta servicios a la agencia. Hereda de Persona.
 */
public class Proveedor extends Persona {

    private String empresa;
    private String servicio;

    public Proveedor(String nombre, Rut rut, Direccion direccion, String empresa, String servicio) {
        super(nombre, rut, direccion);
        this.empresa = empresa;
        this.servicio = servicio;
    }

    public String getEmpresa() {
        return empresa;
    }

    public void setEmpresa(String empresa) {
        this.empresa = empresa;
    }

    public String getServicio() {
        return servicio;
    }

    public void setServicio(String servicio) {
        this.servicio = servicio;
    }

    @Override
    public String mostrarDatos() {
        return "PROVEEDOR | " + getNombre() + " | RUT: " + getRut()
                + " | Empresa: " + empresa + " | Servicio: " + servicio;
    }

    @Override
    public String toString() {
        return "Proveedor{" + super.toString() + " | Empresa: " + empresa
                + " | Servicio: " + servicio + "}";
    }
}