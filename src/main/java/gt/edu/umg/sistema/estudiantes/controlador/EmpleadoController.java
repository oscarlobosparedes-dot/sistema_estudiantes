package gt.edu.umg.sistema.estudiantes.controlador;

import gt.edu.umg.sistema.estudiantes.dao.EmpleadoDAOImpl;
import gt.edu.umg.sistema.estudiantes.modelo.Empleado;
import java.util.List;

public class EmpleadoController {

    private final EmpleadoDAOImpl dao = new EmpleadoDAOImpl();

    public void guardar(Empleado empleado) {
        dao.guardar(empleado);
    }

    public List<Empleado> listar() {
        return dao.listar();
    }

    public void actualizar(Empleado empleado) {
        dao.actualizar(empleado);
    }

    public void eliminar(int id) {
        dao.eliminar(id);
    }
}
