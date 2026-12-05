/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author HP I3
 */



import conexion.ConexionBD;
import modelo.Movimiento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Acceso a datos de los movimientos bancarios.
 */
public class MovimientoDAO {

    public List<Movimiento> listarPorCuenta(int idCuenta)
            throws SQLException {

        List<Movimiento> lista = new ArrayList<>();

        String sql = "SELECT * FROM movimientos "
                + "WHERE cuenta_origen = ? OR cuenta_destino = ? "
                + "ORDER BY fecha DESC, id_movimiento DESC";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCuenta);
            ps.setInt(2, idCuenta);

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Movimiento movimiento = convertirMovimiento(rs);
                    lista.add(movimiento);
                }
            }
        }

        return lista;
    }

    /**
     * Consulta todos los movimientos registrados.
     */
    public List<Movimiento> listarTodos()
            throws SQLException {

        List<Movimiento> lista = new ArrayList<>();

        String sql = "SELECT * FROM movimientos "
                + "ORDER BY fecha DESC, id_movimiento DESC";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Movimiento movimiento = convertirMovimiento(rs);
                lista.add(movimiento);
            }
        }

        return lista;
    }

    /**
     * Convierte un registro de MariaDB en un objeto Movimiento.
     */
    private Movimiento convertirMovimiento(ResultSet rs)
            throws SQLException {

        int origen = rs.getInt("cuenta_origen");
        Integer cuentaOrigen = rs.wasNull() ? null : origen;

        int destino = rs.getInt("cuenta_destino");
        Integer cuentaDestino = rs.wasNull() ? null : destino;

        Timestamp timestamp = rs.getTimestamp("fecha");

        Movimiento movimiento = new Movimiento(
                rs.getInt("id_movimiento"),
                cuentaOrigen,
                cuentaDestino,
                rs.getString("tipo"),
                rs.getBigDecimal("monto"),
                timestamp != null ? timestamp.toLocalDateTime() : null,
                rs.getString("estado"),
                rs.getString("detalle")
        );

        return movimiento;
    }
}
