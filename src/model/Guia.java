package model;

/**
 * Guía turístico de la agencia. Hereda de Persona.
 */
public class Guia extends Persona {

    private String especialidad;
    private int aniosExperiencia;

    public Guia(String nombre, Rut rut, Direccion direccion, String especialidad, int aniosExperiencia) {
        super(nombre, rut, direccion);
        this.especialidad = especialidad;
        this.aniosExperiencia = aniosExperiencia;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    public int getAniosExperiencia() {
        return aniosExperiencia;
    }

    public void setAniosExperiencia(int aniosExperiencia) {
        this.aniosExperiencia = aniosExperiencia;
    }

    /**
     * Sobrescribe el registro para dejar constancia del rol específico.
     */
    @Override
    public void registrar() {
        System.out.println("Guía registrado y habilitado para tours: " + getNombre());
    }

    @Override
    public String mostrarDatos() {
        return "GUÍA      | " + getNombre() + " | RUT: " + getRut()
                + " | Especialidad: " + especialidad + " | Experiencia: " + aniosExperiencia + " años";
    }

    @Override
    public String toString() {
        return "Guia{" + super.toString() + " | Especialidad: " + especialidad
                + " | Experiencia: " + aniosExperiencia + " años}";
    }
}
