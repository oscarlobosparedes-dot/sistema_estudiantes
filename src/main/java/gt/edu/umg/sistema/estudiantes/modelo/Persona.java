package gt.edu.umg.sistema.estudiantes.modelo;

/**
 * Clase abstracta base del Sistema de Ventas.
 * Contiene los atributos y el comportamiento comunes a Cliente y Empleado.
 *
 * Al ser 'abstract' NO se puede instanciar directamente: siempre se crea
 * un Cliente o un Empleado. Esto es la HERENCIA del diagrama.
 */
public abstract class Persona {

    private int id;
    private String nombre;
    private String nit;
    private String telefono;

    public Persona() {
    }

    public Persona(int id, String nombre, String nit, String telefono) {
        this.id = id;
        this.nombre = nombre;
        this.nit = nit;
        this.telefono = telefono;
    }

    /**
     * Comportamiento común heredado por las subclases.
     * Empleado lo sobreescribe; Cliente lo usa tal cual.
     */
    public String mostrarInformacion() {
        return "ID: " + id
                + " | Nombre: " + nombre
                + " | NIT: " + nit
                + " | Teléfono: " + telefono;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}
