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
import modelo.Solicitud;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.CallableStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Gestiona las operaciones bancarias.
 * Realiza depositos, retiros y transferencias.
 */
public class OperacionDAO {

    public void registrarOperacion(Solicitud solicitud)
            throws SQLException {

        validarSolicitud(solicitud);

        try (Connection con = ConexionBD.conectar()) {

            try {
                con.setAutoCommit(false);

                // Bloqueamos las cuentas para evitar modificaciones simultaneas.
                Map<Integer, CuentaBloqueada> cuentas =
                        bloquearCuentas(con, solicitud);

                String tipo = solicitud.getTipo().trim().toUpperCase();

                switch (tipo) {

                    case "DEPOSITO":
                        realizarDeposito(con, solicitud, cuentas);
                        break;

                    case "RETIRO":
                        realizarRetiro(con, solicitud, cuentas);
                        break;

                    case "TRANSFERENCIA":
                        realizarTransferencia(con, solicitud, cuentas);
                        break;

                    default:
                        throw new SQLException(
                                "Tipo de operacion no valido."
                        );
                }

                // Registrar el movimiento mediante el procedimiento SQL.
                guardarMovimiento(con, solicitud);

                // Confirmar todos los cambios.
                con.commit();

            } catch (SQLException | RuntimeException e) {

                con.rollback();
                throw e;
            }
        }
    }

    /**
     * Valida los datos recibidos antes de operar.
     */
    private void validarSolicitud(Solicitud solicitud)
            throws SQLException {

        if (solicitud == null) {
            throw new SQLException("La solicitud no puede ser nula.");
        }

        if (solicitud.getTipo() == null
                || solicitud.getTipo().trim().isEmpty()) {
            throw new SQLException("Debe indicar el tipo de operacion.");
        }

        if (solicitud.getMonto() == null
                || solicitud.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new SQLException("El monto debe ser mayor que cero.");
        }

        if (solicitud.getDetalle() == null
                || solicitud.getDetalle().trim().isEmpty()) {
            throw new SQLException("Debe indicar el detalle.");
        }

        String tipo = solicitud.getTipo().trim().toUpperCase();

        switch (tipo) {

            case "DEPOSITO":
                if (solicitud.getCuentaOrigen() != null
                        || solicitud.getCuentaDestino() == null) {
                    throw new SQLException(
                            "Datos incorrectos para el deposito."
                    );
                }
                break;

            case "RETIRO":
                if (solicitud.getCuentaOrigen() == null
                        || solicitud.getCuentaDestino() != null) {
                    throw new SQLException(
                            "Datos incorrectos para el retiro."
                    );
                }
                break;

            case "TRANSFERENCIA":
                if (solicitud.getCuentaOrigen() == null
                        || solicitud.getCuentaDestino() == null
                        || solicitud.getCuentaOrigen().equals(
                                solicitud.getCuentaDestino())) {
                    throw new SQLException(
                            "Datos incorrectos para la transferencia."
                    );
                }
                break;

            default:
                throw new SQLException("Tipo de operacion desconocido.");
        }
    }

    /**
     * Bloquea las cuentas involucradas mientras se realiza la operacion.
     */
    private Map<Integer, CuentaBloqueada> bloquearCuentas(
            Connection con, Solicitud solicitud) throws SQLException {

        List<Integer> ids = new ArrayList<>();

        if (solicitud.getCuentaOrigen() != null) {
            ids.add(solicitud.getCuentaOrigen());
        }

        if (solicitud.getCuentaDestino() != null
                && !ids.contains(solicitud.getCuentaDestino())) {
            ids.add(solicitud.getCuentaDestino());
        }

        StringBuilder sql = new StringBuilder(
                "SELECT id_cuenta, saldo, estado FROM cuentas WHERE id_cuenta IN ("
        );

        for (int i = 0; i < ids.size(); i++) {
            if (i > 0) {
                sql.append(",");
            }
            sql.append("?");
        }

        sql.append(") ORDER BY id_cuenta FOR UPDATE");

        Map<Integer, CuentaBloqueada> cuentas = new HashMap<>();

        try (PreparedStatement ps = con.prepareStatement(sql.toString())) {

            for (int i = 0; i < ids.size(); i++) {
                ps.setInt(i + 1, ids.get(i));
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    int id = rs.getInt("id_cuenta");
                    BigDecimal saldo = rs.getBigDecimal("saldo");
                    String estado = rs.getString("estado");

                    cuentas.put(
                            id,
                            new CuentaBloqueada(saldo, estado)
                    );
                }
            }
        }

        if (cuentas.size() != ids.size()) {
            throw new SQLException("Una de las cuentas no existe.");
        }

        return cuentas;
    }

    /**
     * Realiza un deposito en una cuenta.
     */
    private void realizarDeposito(
            Connection con,
            Solicitud solicitud,
            Map<Integer, CuentaBloqueada> cuentas)
            throws SQLException {

        int idDestino = solicitud.getCuentaDestino();

        CuentaBloqueada destino = cuentas.get(idDestino);

        validarCuentaActiva(destino);

        String sql = "UPDATE cuentas SET saldo = saldo + ? "
                + "WHERE id_cuenta = ? AND estado = 'ACTIVA'";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, solicitud.getMonto());
            ps.setInt(2, idDestino);

            comprobarActualizacion(ps.executeUpdate());
        }
    }

    /**
     * Realiza un retiro de una cuenta.
     */
    private void realizarRetiro(
            Connection con,
            Solicitud solicitud,
            Map<Integer, CuentaBloqueada> cuentas)
            throws SQLException {

        int idOrigen = solicitud.getCuentaOrigen();

        CuentaBloqueada origen = cuentas.get(idOrigen);

        validarCuentaActiva(origen);
        validarSaldo(origen, solicitud.getMonto());

        String sql = "UPDATE cuentas SET saldo = saldo - ? "
                + "WHERE id_cuenta = ? AND estado = 'ACTIVA'";

        try (PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setBigDecimal(1, solicitud.getMonto());
            ps.setInt(2, idOrigen);

            comprobarActualizacion(ps.executeUpdate());
        }
    }

    /**
     * Transfiere dinero entre dos cuentas.
     */
    private void realizarTransferencia(
            Connection con,
            Solicitud solicitud,
            Map<Integer, CuentaBloqueada> cuentas)
            throws SQLException {

        int idOrigen = solicitud.getCuentaOrigen();
        int idDestino = solicitud.getCuentaDestino();

        CuentaBloqueada origen = cuentas.get(idOrigen);
        CuentaBloqueada destino = cuentas.get(idDestino);

        validarCuentaActiva(origen);
        validarCuentaActiva(destino);
        validarSaldo(origen, solicitud.getMonto());

        // Descontar dinero de la cuenta origen.
        String sqlOrigen = "UPDATE cuentas SET saldo = saldo - ? "
                + "WHERE id_cuenta = ? AND estado = 'ACTIVA'";

        try (PreparedStatement ps = con.prepareStatement(sqlOrigen)) {

            ps.setBigDecimal(1, solicitud.getMonto());
            ps.setInt(2, idOrigen);

            comprobarActualizacion(ps.executeUpdate());
        }

        // Agregar dinero a la cuenta destino.
        String sqlDestino = "UPDATE cuentas SET saldo = saldo + ? "
                + "WHERE id_cuenta = ? AND estado = 'ACTIVA'";

        try (PreparedStatement ps = con.prepareStatement(sqlDestino)) {

            ps.setBigDecimal(1, solicitud.getMonto());
            ps.setInt(2, idDestino);

            comprobarActualizacion(ps.executeUpdate());
        }
    }

    /**
     * Guarda el movimiento utilizando el procedimiento almacenado.
     */
    private void guardarMovimiento(
            Connection con, Solicitud solicitud)
            throws SQLException {

        String sql = "{CALL sp_registrar_movimiento(?, ?, ?, ?, ?, ?)}";

        try (CallableStatement cs = con.prepareCall(sql)) {

            if (solicitud.getCuentaOrigen() == null) {
                cs.setNull(1, Types.INTEGER);
            } else {
                cs.setInt(1, solicitud.getCuentaOrigen());
            }

            if (solicitud.getCuentaDestino() == null) {
                cs.setNull(2, Types.INTEGER);
            } else {
                cs.setInt(2, solicitud.getCuentaDestino());
            }

            cs.setString(3, solicitud.getTipo().trim().toUpperCase());
            cs.setBigDecimal(4, solicitud.getMonto());
            cs.setString(5, "APLICADO");
            cs.setString(6, solicitud.getDetalle().trim());

            cs.execute();
        }
    }

    /**
     * Comprueba que la cuenta exista y este activa.
     */
    private void validarCuentaActiva(CuentaBloqueada cuenta)
            throws SQLException {

        if (cuenta == null) {
            throw new SQLException("La cuenta no existe.");
        }

        if (!"ACTIVA".equals(cuenta.estado)) {
            throw new SQLException("La cuenta no esta activa.");
        }
    }

    /**
     * Comprueba que exista saldo suficiente.
     */
    private void validarSaldo(
            CuentaBloqueada cuenta, BigDecimal monto)
            throws SQLException {

        if (cuenta.saldo.compareTo(monto) < 0) {
            throw new SQLException("Saldo insuficiente.");
        }
    }

    /**
     * Comprueba que se haya actualizado una cuenta.
     */
    private void comprobarActualizacion(int filas)
            throws SQLException {

        if (filas != 1) {
            throw new SQLException(
                    "No fue posible actualizar el saldo de la cuenta."
            );
        }
    }

    /**
     * Representa temporalmente los datos bloqueados de una cuenta.
     */
    private static class CuentaBloqueada {

        private final BigDecimal saldo;
        private final String estado;

        public CuentaBloqueada(BigDecimal saldo, String estado) {
            this.saldo = saldo;
            this.estado = estado;
        }
    }
}
