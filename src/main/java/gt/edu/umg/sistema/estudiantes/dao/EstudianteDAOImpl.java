/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.umg.sistema.estudiantes.dao;

import gt.edu.umg.sistema.estudiantes.conexion.ConexionBD;
import gt.edu.umg.sistema.estudiantes.modelo.Estudiante;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * Implementacion de EstudianteDAO usando JDBC contra MySQL.
 *
 * @author maorozco
 */
public class EstudianteDAOImpl implements EstudianteDAO {

    @Override
    public void guardar(Estudiante estudiante) {
        String sql = "INSERT INTO estudiantes (nombres, apellidos, carnet, email) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombres());
            ps.setString(2, estudiante.getApellidos());
            ps.setString(3, estudiante.getCarnet());
            ps.setString(4, estudiante.getEmail());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al guardar el estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    public List<Estudiante> listar() {
        List<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id, nombres, apellidos, carnet, email FROM estudiantes ORDER BY id";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estudiante e = new Estudiante();
                e.setId(rs.getInt("id"));
                e.setNombres(rs.getString("nombres"));
                e.setApellidos(rs.getString("apellidos"));
                e.setCarnet(rs.getString("carnet"));
                e.setEmail(rs.getString("email"));
                lista.add(e);
            }
        } catch (SQLException e) {
            throw new RuntimeException("Error al listar los estudiantes: " + e.getMessage(), e);
        }
        return lista;
    }

    @Override
    public void actualizar(Estudiante estudiante) {
        String sql = "UPDATE estudiantes SET nombres = ?, apellidos = ?, carnet = ?, email = ? WHERE id = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, estudiante.getNombres());
            ps.setString(2, estudiante.getApellidos());
            ps.setString(3, estudiante.getCarnet());
            ps.setString(4, estudiante.getEmail());
            ps.setInt(5, estudiante.getId());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al actualizar el estudiante: " + e.getMessage(), e);
        }
    }

    @Override
    public void eliminar(int id) {
        String sql = "DELETE FROM estudiantes WHERE id = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("Error al eliminar el estudiante: " + e.getMessage(), e);
        }
    }
}
