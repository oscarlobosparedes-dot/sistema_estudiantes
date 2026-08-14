package gt.edu.umg.sistema.estudiantes.modelo;

/**
 * Cliente HEREDA de Persona (palabra clave 'extends').
 * Reutiliza id, nombre, nit, telefono y mostrarInformacion() de Persona,
 * y agrega su propio atributo: direccion.
 */
public class Cliente extends Persona {

    private String direccion;

    public Cliente() {
    }

    public Cliente(int id, String nombre, String nit, String telefono, String direccion) {
        super(id, nombre, nit, telefono); // llama al constructor de Persona
        this.direccion = direccion;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
}
