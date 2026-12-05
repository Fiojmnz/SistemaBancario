/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Cliente;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author AsusVivobook
 */
public class ClienteDAO {

    public boolean registrar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO clientes " + "(identificacion, nombre, telefono, correo) " + "VALUES (?, ?, ?, ?)";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getIdentificacion());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());

            return ps.executeUpdate() > 0;
        }
    }

    public List<Cliente> listar() throws SQLException {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM clientes ORDER BY id_cliente";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Cliente cliente = new Cliente(
                        rs.getInt("id_cliente"),
                        rs.getString("identificacion"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo")
                );

                lista.add(cliente);
            }
        }

        return lista;
    }

    public List<Cliente> buscar(String texto) throws SQLException {

        List<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM clientes " + "WHERE nombre LIKE ? OR identificacion LIKE ? " + "ORDER BY nombre";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, "%" + texto + "%");
            ps.setString(2, "%" + texto + "%");

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    Cliente cliente = new Cliente(
                            rs.getInt("id_cliente"),
                            rs.getString("identificacion"),
                            rs.getString("nombre"),
                            rs.getString("telefono"),
                            rs.getString("correo")
                    );

                    lista.add(cliente);
                }
            }
        }

        return lista;
    }

    public boolean modificar(Cliente cliente) throws SQLException {

        String sql = "UPDATE clientes SET " + "identificacion = ?, nombre = ?, " + "telefono = ?, correo = ? " + "WHERE id_cliente = ?";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getIdentificacion());
            ps.setString(2, cliente.getNombre());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());
            ps.setInt(5, cliente.getIdCliente());

            return ps.executeUpdate() > 0;
        }
    }

    public boolean eliminar(int idCliente) throws SQLException {

        String sql = "DELETE FROM clientes " + "WHERE id_cliente = ? " + "AND NOT EXISTS (" + "SELECT 1 FROM cuentas " + "WHERE cuentas.id_cliente = clientes.id_cliente)";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            return ps.executeUpdate() > 0;
        }
    }
}