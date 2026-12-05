/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author HP I3
 */



import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Representa un movimiento bancario.
 * Corresponde a la tabla movimientos de MariaDB.
 */
public class Movimiento {

    private int idMovimiento;
    private Integer cuentaOrigen;
    private Integer cuentaDestino;
    private String tipo;
    private BigDecimal monto;
    private LocalDateTime fecha;
    private String estado;
    private String detalle;

    // Constructor vacío
    public Movimiento() {
    }

    // Constructor completo
    public Movimiento(int idMovimiento, Integer cuentaOrigen,
            Integer cuentaDestino, String tipo, BigDecimal monto,
            LocalDateTime fecha, String estado, String detalle) {

        this.idMovimiento = idMovimiento;
        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.tipo = tipo;
        this.monto = monto;
        this.fecha = fecha;
        this.estado = estado;
        this.detalle = detalle;
    }

    // Constructor para registrar un movimiento nuevo
    public Movimiento(Integer cuentaOrigen, Integer cuentaDestino,
            String tipo, BigDecimal monto, String estado, String detalle) {

        this.cuentaOrigen = cuentaOrigen;
        this.cuentaDestino = cuentaDestino;
        this.tipo = tipo;
        this.monto = monto;
        this.estado = estado;
        this.detalle = detalle;
    }

    public int getIdMovimiento() {
        return idMovimiento;
    }

    public void setIdMovimiento(int idMovimiento) {
        this.idMovimiento = idMovimiento;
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

    public LocalDateTime getFecha() {
        return fecha;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getDetalle() {
        return detalle;
    }

    public void setDetalle(String detalle) {
        this.detalle = detalle;
    }

    @Override
    public String toString() {
        return "Movimiento{" +
                "idMovimiento=" + idMovimiento +
                ", cuentaOrigen=" + cuentaOrigen +
                ", cuentaDestino=" + cuentaDestino +
                ", tipo='" + tipo + '\'' +
                ", monto=" + monto +
                ", fecha=" + fecha +
                ", estado='" + estado + '\'' +
                ", detalle='" + detalle + '\'' +
                '}';
    }
}

