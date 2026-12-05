/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

/**
 *
 * @author HP I3
 */

import dao.MovimientoDAO;
import modelo.Movimiento;

import java.sql.SQLException;
import java.util.List;


public class MovimientoControlador {

    private final MovimientoDAO movimientoDAO;

    /**
     * Constructor del controlador.
     */
    public MovimientoControlador() {
        movimientoDAO = new MovimientoDAO();
    }

    /**
     * Consulta todos los movimientos registrados.
     */
    public List<Movimiento> listarMovimientos()
            throws SQLException {

        return movimientoDAO.listarTodos();
    }

    /**
     * Consulta los movimientos de una cuenta.
     *
     * @param idCuenta identificador de la cuenta
     */
    public List<Movimiento> listarMovimientosPorCuenta(int idCuenta)
            throws SQLException {

        if (idCuenta <= 0) {
            throw new IllegalArgumentException(
                    "El identificador de la cuenta debe ser valido."
            );
        }

        return movimientoDAO.listarPorCuenta(idCuenta);
    }
}
