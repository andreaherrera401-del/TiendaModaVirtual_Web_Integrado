package com.tiendamoda.entity;

public class Pago {
    private int idPago;
    private int idPedido;
    private double monto;
    private String metodo;
    private String fecha;

    public Pago() {
    }

    public Pago(int idPago, int idPedido, double monto, String metodo, String fecha) {
        this.idPago = idPago;
        this.idPedido = idPedido;
        this.monto = monto;
        this.metodo = metodo;
        this.fecha = fecha;
    }

    public int getIdPago() {
        return idPago;
    }

    public void setIdPago(int idPago) {
        this.idPago = idPago;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getMetodo() {
        return metodo;
    }

    public void setMetodo(String metodo) {
        this.metodo = metodo;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
