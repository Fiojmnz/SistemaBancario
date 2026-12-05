/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import dao.ClienteDAO;
import modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author AsusVivobook
 */
public class ClienteControlador {

    private final ClienteDAO clienteDAO;

    public ClienteControlador() {
        clienteDAO = new ClienteDAO();
    }

    public boolean registrarCliente(Cliente cliente)
            throws SQLException {
        return clienteDAO.registrar(cliente);
    }

    public List<Cliente> listarClientes()
            throws SQLException {
        return clienteDAO.listar();
    }

    public List<Cliente> buscarClientes(String texto)
            throws SQLException {
        return clienteDAO.buscar(texto);
    }

    public boolean modificarCliente(Cliente cliente)
            throws SQLException {
        return clienteDAO.modificar(cliente);
    }

    public boolean eliminarCliente(int idCliente)
            throws SQLException {
        return clienteDAO.eliminar(idCliente);
    }
}