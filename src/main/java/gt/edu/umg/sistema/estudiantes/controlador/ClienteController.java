package gt.edu.umg.sistema.estudiantes.controlador;

import gt.edu.umg.sistema.estudiantes.dao.ClienteDAOImpl;
import gt.edu.umg.sistema.estudiantes.modelo.Cliente;
import java.util.List;

public class ClienteController {

    private final ClienteDAOImpl dao = new ClienteDAOImpl();

    public void guardar(Cliente cliente) {
        dao.guardar(cliente);
    }

    public List<Cliente> listar() {
        return dao.listar();
    }

    public void actualizar(Cliente cliente) {
        dao.actualizar(cliente);
    }

    public void eliminar(int id) {
        dao.eliminar(id);
    }
}
