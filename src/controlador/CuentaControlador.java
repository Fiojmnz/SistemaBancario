/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.CuentaDAO;
import modelo.Cuenta;
import java.sql.SQLException;
import java.util.List;
/**
 *
 * @author AsusVivobook
 */
public class CuentaControlador {
    
    private final CuentaDAO cuentaDAO;

    public CuentaControlador() {
        cuentaDAO = new CuentaDAO();
    }

    public int crearCuenta(int idCliente) throws SQLException {
        return cuentaDAO.crearCuenta(idCliente);
    }

    public List<Cuenta> listarCuentas() throws SQLException {
        return cuentaDAO.listar();
    }

    public List<Cuenta> listarCuentasPorCliente(int idCliente)
            throws SQLException {
        return cuentaDAO.listarPorCliente(idCliente);
    }

    public boolean cerrarCuenta(int idCuenta) throws SQLException {
        return cuentaDAO.cerrarCuenta(idCuenta);
    }
}