/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemabancario;

import controlador.ClienteControlador;
import modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

/**
 *
 * @author AsusVivobook
 */
public class SistemaBancario {

    public static void main(String[] args) {

        ClienteControlador controlador = new ClienteControlador();

        try {

            List<Cliente> clientes = controlador.listarClientes();

            System.out.println("LISTA DE CLIENTES");

            for (Cliente cliente : clientes) {
                System.out.println(
                        cliente.getIdCliente() + " - "
                        + cliente.getNombre() + " - "
                        + cliente.getIdentificacion()
                );
            }

        } catch (SQLException e) {
            System.out.println("Error al consultar clientes:");
            System.out.println(e.getMessage());
        }
    }
}
