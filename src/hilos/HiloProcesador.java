/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hilos;

import controlador.OperacionControlador;
import modelo.Solicitud;
import java.sql.SQLException;
import java.util.concurrent.BlockingQueue;

/**
 *
 * @author AsusVivobook
 */
public class HiloProcesador implements Runnable {

    private final BlockingQueue<Solicitud> cola;
    private final OperacionControlador controlador;
    private final String nombre;

    public HiloProcesador(BlockingQueue<Solicitud> cola, String nombre) {
        
        this.cola = cola;
        this.nombre = nombre;
        this.controlador = new OperacionControlador();
    }

    @Override
    public void run() {

        System.out.println(nombre + " iniciado");

        while (!Thread.currentThread().isInterrupted()) {

            try {
                Solicitud solicitud = cola.take();

                System.out.println(nombre + " procesando: " + solicitud.getTipo());

                try {
                    controlador.registrarOperacion(solicitud);

                    System.out.println(nombre + ": operación realizada correctamente");

                } catch (SQLException e) {

                    System.out.println(nombre + ": error al procesar operación: " + e.getMessage());
                }

            } catch (InterruptedException e) {

                Thread.currentThread().interrupt();
                System.out.println(nombre + " detenido");
            }
        }
    }
}