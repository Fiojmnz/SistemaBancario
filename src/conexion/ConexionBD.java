/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package conexion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 *
 * @author AsusVivobook
 */
public class ConexionBD {

    private static final String URL = "jdbc:mariadb://localhost:3306/sistema_bancario?sslMode=disable";;

    private static final String USUARIO = "usuario_banco";
    private static final String CLAVE = "Banco2026";

    public static Connection conectar() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CLAVE);
    }
}
