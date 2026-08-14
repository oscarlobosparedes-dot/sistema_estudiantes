package gt.edu.umg.sistema.estudiantes.controlador;

import gt.edu.umg.sistema.estudiantes.dao.ProductoDAOImpl;
import gt.edu.umg.sistema.estudiantes.modelo.Producto;
import java.util.List;

public class ProductoController {

    private final ProductoDAOImpl dao = new ProductoDAOImpl();

    public void guardar(Producto producto) {
        dao.guardar(producto);
    }

    public List<Producto> listar() {
        return dao.listar();
    }

    public void actualizar(Producto producto) {
        dao.actualizar(producto);
    }

    public void eliminar(int id) {
        dao.eliminar(id);
    }
}
