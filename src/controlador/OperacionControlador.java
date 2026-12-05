/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author HP I3
 */

import dao.OperacionDAO;
import modelo.Solicitud;
import java.sql.SQLException;

/**
 * Controlador encargado de gestionar las operaciones bancarias.
 */
public class OperacionControlador {

    private final OperacionDAO operacionDAO;

    /**
     * Constructor del controlador.
     */
    public OperacionControlador() {
        operacionDAO = new OperacionDAO();
    }

    /**
     * Registra una operacion bancaria.
     *
     * @param solicitud datos de la operacion solicitada
     * @throws SQLException si ocurre un error en la base de datos
     */
    public void registrarOperacion(Solicitud solicitud)
            throws SQLException {

        if (solicitud == null) {
            throw new IllegalArgumentException(
                    "La solicitud no puede estar vacia."
            );
        }

        operacionDAO.registrarOperacion(solicitud);
    }

    /**
     * Registra un deposito.
     */
    public void depositar(int cuentaDestino,
            java.math.BigDecimal monto, String detalle)
            throws SQLException {

        Solicitud solicitud = new Solicitud(
                null,
                cuentaDestino,
                "DEPOSITO",
                monto,
                detalle
        );

        registrarOperacion(solicitud);
    }

    /**
     * Registra un retiro.
     */
    public void retirar(int cuentaOrigen,
            java.math.BigDecimal monto, String detalle)
            throws SQLException {

        Solicitud solicitud = new Solicitud(
                cuentaOrigen,
                null,
                "RETIRO",
                monto,
                detalle
        );

        registrarOperacion(solicitud);
    }

    /**
     * Registra una transferencia entre cuentas.
     */
    public void transferir(int cuentaOrigen,
            int cuentaDestino,
            java.math.BigDecimal monto,
            String detalle)
            throws SQLException {

        Solicitud solicitud = new Solicitud(
                cuentaOrigen,
                cuentaDestino,
                "TRANSFERENCIA",
                monto,
                detalle
        );

        registrarOperacion(solicitud);
    }
}
