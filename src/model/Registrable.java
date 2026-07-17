package model;

/**
 * Interfaz común a todas las entidades que el sistema puede registrar.
 * Define un comportamiento que las clases se obligan a implementar,
 * permitiendo tratarlas de forma uniforme en colecciones polimórficas.
 */
public interface Registrable {

    /**
     * Deja constancia del registro de la entidad en el sistema.
     */
    void registrar();

    /**
     * Devuelve un resumen con los datos de la entidad.
     */
    String mostrarDatos();
}
