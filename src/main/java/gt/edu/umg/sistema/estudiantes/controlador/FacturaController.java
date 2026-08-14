package gt.edu.umg.sistema.estudiantes.controlador;

import gt.edu.umg.sistema.estudiantes.dao.FacturaDAOImpl;
import gt.edu.umg.sistema.estudiantes.modelo.Factura;
import java.util.List;

public class FacturaController {

    private final FacturaDAOImpl dao = new FacturaDAOImpl();

    public void guardar(Factura factura) {
        dao.guardar(factura);
    }

    public List<Factura> listar() {
        return dao.listar();
    }
}
