package com.tiendamoda.entity;

public class Pedido {
    private int idPedido;
    private String fecha;
    private int idCliente;
    private String estado;
    private String nombreCliente;

    public Pedido() {
    }

    public Pedido(int idPedido, String fecha, int idCliente, String estado) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.idCliente = idCliente;
        this.estado = estado;
    }

    public String getNombreCliente() {
        return nombreCliente;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente=nombreCliente;
    }
}
