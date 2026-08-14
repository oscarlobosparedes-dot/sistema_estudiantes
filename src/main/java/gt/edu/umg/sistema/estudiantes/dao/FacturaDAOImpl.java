package gt.edu.umg.sistema.estudiantes.dao;

import gt.edu.umg.sistema.estudiantes.conexion.ConexionBD;
import gt.edu.umg.sistema.estudiantes.modelo.Cliente;
import gt.edu.umg.sistema.estudiantes.modelo.DetalleFactura;
import gt.edu.umg.sistema.estudiantes.modelo.Factura;
import gt.edu.umg.sistema.estudiantes.modelo.Producto;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion de FacturaDAO usando JDBC contra MySQL.
 * Guarda la cabecera (con referencia al cliente) y sus detalles dentro
 * de una transaccion. El id de la factura lo genera la base de datos.
 */
public class FacturaDAOImpl implements FacturaDAO {

    @Override
    public void guardar(Factura factura) {
        String sqlFactura = "INSERT INTO factura (fecha, cliente_id, total) VALUES (?, ?, ?)";
        String sqlDetalle = "INSERT INTO detalle_factura (factura_id, producto_id, cantidad, precio_unitario, subtotal) VALUES (?, ?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar()) {
            con.setAutoCommit(false);
            try {
                try (PreparedStatement psF = con.prepareStatement(sqlFactura, Statement.RETURN_GENERATED_KEYS)) {
                    psF.setDate(1, Date.valueOf(factura.getFecha()));
                    psF.setInt(2, factura.getCliente().getId());
                    psF.setDouble(3, factura.calcularTotal());
                    psF.executeUpdate();
                    try (ResultSet keys = psF.getGeneratedKeys()) {
                        if (keys.next()) {
                            factura.setIdFactura(keys.getInt(1));
                        } else {
                            throw new SQLException("No se pudo obtener el id generado de la factura.");
                        }
                    }
                }

                try (PreparedStatement psD = con.prepareStatement(sqlDetalle)) {
                    for (DetalleFactura d : factura.getDetalles()) {
                        psD.setInt(1, factura.getIdFactura());
                        psD.setInt(2, d.getProducto().getIdProducto());
                        psD.setInt(3, d.getCantidad());
                        psD.setDouble(4, d.getPrecioUnitario());
                        psD.setDouble(5, d.calcularSubtotal());
                        psD.addBatch();
                    }
                    psD.executeBatch();
                }

                con.commit();
            } catch (SQLException e) {
                con.rollback();
                throw e;
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar la factura: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Factura> listar() {
        List<Factura> facturas = new ArrayList<>();
        String sqlF = "SELECT f.id_factura, f.fecha, c.id AS cid, c.nombre, c.nit, c.telefono, c.direccion "
                + "FROM factura f INNER JOIN cliente c ON f.cliente_id = c.id ORDER BY f.id_factura";
        String sqlD = "SELECT d.cantidad, d.precio_unitario, p.id_producto, p.nombre, p.precio, p.existencia "
                + "FROM detalle_factura d INNER JOIN producto p ON d.producto_id = p.id_producto "
                + "WHERE d.factura_id = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement psF = con.prepareStatement(sqlF);
             ResultSet rsF = psF.executeQuery()) {

            while (rsF.next()) {
                Cliente c = new Cliente();
                c.setId(rsF.getInt("cid"));
                c.setNombre(rsF.getString("nombre"));
                c.setNit(rsF.getString("nit"));
                c.setTelefono(rsF.getString("telefono"));
                c.setDireccion(rsF.getString("direccion"));

                Factura f = new Factura();
                f.setIdFactura(rsF.getInt("id_factura"));
                f.setFecha(rsF.getDate("fecha").toLocalDate());
                f.setCliente(c);

                try (PreparedStatement psD = con.prepareStatement(sqlD)) {
                    psD.setInt(1, f.getIdFactura());
                    try (ResultSet rsD = psD.executeQuery()) {
                        while (rsD.next()) {
                            Producto p = new Producto(
                                    rsD.getInt("id_producto"),
                                    rsD.getString("nombre"),
                                    rsD.getDouble("precio"),
                                    rsD.getInt("existencia"));
                            DetalleFactura d = new DetalleFactura(p, rsD.getInt("cantidad"), rsD.getDouble("precio_unitario"));
                            f.agregarDetalle(d);
                        }
                    }
                }
                facturas.add(f);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar las facturas: " + e.getMessage(), e);
        }
        return facturas;
    }
}
