/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sistemabancario;

import hilos.ColaSolicitudes;
import modelo.Solicitud;
import java.math.BigDecimal;

/**
 *
 * @author AsusVivobook
 */
public class SistemaBancario {

    public static void main(String[] args) {
        ColaSolicitudes cola = new ColaSolicitudes();

        cola.iniciarProcesadores();

        Solicitud solicitud1 = new Solicitud(
                null,
                1,
                "DEPOSITO",
                new BigDecimal("1000.00"),
                "Prueba de deposito"
        );

        Solicitud solicitud2 = new Solicitud(
                1,
                null,
                "RETIRO",
                new BigDecimal("500.00"),
                "Prueba de retiro"
        );

        cola.agregarSolicitud(solicitud1);
        cola.agregarSolicitud(solicitud2);
    }
}
