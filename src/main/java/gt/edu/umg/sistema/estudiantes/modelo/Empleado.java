package gt.edu.umg.sistema.estudiantes.modelo;

/**
 * Empleado HEREDA de Persona (extends).
 * Agrega codigoEmpleado y puesto, y SOBREESCRIBE mostrarInformacion()
 * para incluir sus datos propios. Esto es polimorfismo: el mismo método
 * se comporta distinto en Empleado que en Cliente.
 */
public class Empleado extends Persona {

    private String codigoEmpleado;
    private String puesto;

    public Empleado() {
    }

    public Empleado(int id, String nombre, String nit, String telefono,
                    String codigoEmpleado, String puesto) {
        super(id, nombre, nit, telefono);
        this.codigoEmpleado = codigoEmpleado;
        this.puesto = puesto;
    }

    @Override
    public String mostrarInformacion() {
        // Reutiliza la información de Persona (super) y le agrega la del Empleado
        return super.mostrarInformacion()
                + " | Código: " + codigoEmpleado
                + " | Puesto: " + puesto;
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }

    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getPuesto() {
        return puesto;
    }

    public void setPuesto(String puesto) {
        this.puesto = puesto;
    }
}
