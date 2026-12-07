/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hilos;

import modelo.Solicitud;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 *
 * @author AsusVivobook
 */
public class ColaSolicitudes {

    private final BlockingQueue<Solicitud> cola;

    private Thread hilo1;
    private Thread hilo2;

    private boolean iniciada;

    public ColaSolicitudes() {
        cola = new LinkedBlockingQueue<>();
        iniciada = false;
    }

    public synchronized void iniciarProcesadores() {

        if (iniciada) {
            return;
        }

        hilo1 = new Thread(new HiloProcesador(cola, "Hilo 1"));

        hilo2 = new Thread( new HiloProcesador(cola, "Hilo 2"));

        hilo1.start();
        hilo2.start();

        iniciada = true;

        System.out.println("Los dos procesadores están activos");
    }

    public void agregarSolicitud(Solicitud solicitud) {

        if (!iniciada) {
            throw new IllegalStateException("Primero debe iniciar los procesadores");
        }

        if (solicitud == null) {
            throw new IllegalArgumentException("La solicitud no puede ser nula");
        }

        cola.offer(solicitud);

        System.out.println("Solicitud agregada. Pendientes: " + cola.size());
    }

    public int cantidadPendiente() {
        return cola.size();
    }

    public synchronized void detenerProcesadores() {

        if (!iniciada) {
            return;
        }

        hilo1.interrupt();
        hilo2.interrupt();

        iniciada = false;

        System.out.println("Se detuvieron los procesadores");
    }
}