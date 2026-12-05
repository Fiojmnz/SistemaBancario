/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.math.BigDecimal;
/**
 *
 * @author HP I3
 /*/


/**
 * Representa una solicitud de operacion bancaria.
 */
public class Solicitud {

    private Integer cuentaOrigen;
    private Integer cuentaDestino;
    private String tipo;
    private BigDecimal monto;
    private String detalle;

    // Constructor vacio
    public Solicitud() {
    }

    // Constructor completo
    public Solicitud(Integer cuentaOrigen, Integer cuentaDestino,
            String tipo, BigDecimal monto, String detalle) {

        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.tipo = tipo;
        this.monto = monto;
        this.detalle = detalle;
    }

    public Integer getCuentaOrigen() {
        return cuentaOrigen;
    }

    public void setCuentaOrigen(Integer cuentaOrigen) {
        this.cuentaOrigen = cuentaOrigen;
    }

    public Integer getCuentaDestino() {
        return cuentaDestino;
    }

    public void setCuentaDestino(Integer cuentaDestino) {
        this.cuentaDestino = cuentaDestino;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public BigDecimal getMonto() {
        return monto;
    }

    public void setMonto(BigDecimal monto) {
        this.monto = monto;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    @Override
    public String toString() {
        return "Solicitud{" +
                "cuentaOrigen=" + cuentaOrigen +
                ", cuentaDestino=" + cuentaDestino +
                ", tipo='" + tipo + '\'' +
                ", monto=" + monto +
                ", detalle='" + detalle + '\'' +
                '}';
    }
}

