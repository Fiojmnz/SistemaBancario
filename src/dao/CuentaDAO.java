/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import conexion.ConexionBD;
import modelo.Cuenta;
import java.sql.Connection;
import java.sql.CallableStatement;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author AsusVivobook
 */
public class CuentaDAO {

    public int crearCuenta(int idCliente) throws SQLException {

        String sql = "{CALL sp_crear_cuenta(?, ?)}";

        try (Connection con = ConexionBD.conectar(); CallableStatement cs = con.prepareCall(sql)) {

            cs.setInt(1, idCliente);
            cs.registerOutParameter(2, Types.INTEGER);

            cs.execute();

            return cs.getInt(2);
        }
    }

    public List<Cuenta> listar() throws SQLException {

        List<Cuenta> lista = new ArrayList<>();

        String sql = "SELECT * FROM cuentas ORDER BY id_cuenta";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                lista.add(mapearCuenta(rs));
            }
        }

        return lista;
    }

    public List<Cuenta> listarPorCliente(int idCliente)
            throws SQLException {

        List<Cuenta> lista = new ArrayList<>();

        String sql = "SELECT * FROM cuentas "
                + "WHERE id_cliente = ? ORDER BY id_cuenta";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(mapearCuenta(rs));
                }
            }
        }

        return lista;
    }

    public boolean cerrarCuenta(int idCuenta) throws SQLException {

        String sql = "UPDATE cuentas SET estado = 'CERRADA' " + "WHERE id_cuenta = ? " + "AND saldo = 0 "  + "AND estado = 'ACTIVA'";

        try (Connection con = ConexionBD.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCuenta);

            return ps.executeUpdate() > 0;
        }
    }

    private Cuenta mapearCuenta(ResultSet rs) throws SQLException {

        return new Cuenta(
                rs.getInt("id_cuenta"),
                rs.getInt("id_cliente"),
                rs.getString("numero_cuenta"),
                rs.getBigDecimal("saldo"),
                rs.getTimestamp("fecha_apertura").toLocalDateTime(),
                rs.getString("estado")
        );
    }

}