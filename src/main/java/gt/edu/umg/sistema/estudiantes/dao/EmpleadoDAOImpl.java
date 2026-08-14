package gt.edu.umg.sistema.estudiantes.dao;

import gt.edu.umg.sistema.estudiantes.conexion.ConexionBD;
import gt.edu.umg.sistema.estudiantes.modelo.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion de EmpleadoDAO usando JDBC contra MySQL.
 */
public class EmpleadoDAOImpl implements EmpleadoDAO {

    @Override
    public void guardar(Empleado emp) {
        String sql = "INSERT INTO empleado (nombre, nit, telefono, codigo_empleado, puesto) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getNit());
            ps.setString(3, emp.getTelefono());
            ps.setString(4, emp.getCodigoEmpleado());
            ps.setString(5, emp.getPuesto());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el empleado: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Empleado> listar() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, nit, telefono, codigo_empleado, puesto FROM empleado ORDER BY id";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Empleado emp = new Empleado();
                emp.setId(rs.getInt("id"));
                emp.setNombre(rs.getString("nombre"));
                emp.setNit(rs.getString("nit"));
                emp.setTelefono(rs.getString("telefono"));
                emp.setCodigoEmpleado(rs.getString("codigo_empleado"));
                emp.setPuesto(rs.getString("puesto"));
                lista.add(emp);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los empleados: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void actualizar(Empleado emp) {
        String sql = "UPDATE empleado SET nombre = ?, nit = ?, telefono = ?, codigo_empleado = ?, puesto = ? WHERE id = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getNit());
            ps.setString(3, emp.getTelefono());
            ps.setString(4, emp.getCodigoEmpleado());
            ps.setString(5, emp.getPuesto());
            ps.setInt(6, emp.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el empleado: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM empleado WHERE id = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el empleado: " + e.getMessage(), e);
        }
    }
}
