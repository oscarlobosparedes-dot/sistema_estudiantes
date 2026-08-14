/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package gt.edu.umg.sistema.estudiantes.conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Clase centralizada para obtener la conexion a la base de datos MySQL.
 * Ajusta USUARIO y PASSWORD segun tu instalacion local si es necesario.
 *
 * @author maorozco
 */
public class ConexionBD {

    private static final String URL = "jdbc:mysql://localhost:3306/sistema_estudiantes_db?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    private static final String PASSWORD = "Caudales1.";

    public static Connection conectar() throws SQLException {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontro el driver de MySQL (mysql-connector-j) en el classpath.", e);
        }
        return DriverManager.getConnection(URL, USUARIO, PASSWORD);
    }
}
