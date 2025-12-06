package com.tiendamoda.entity;

public class Carrito {
    private int idCarrito;
    private int idCliente;
    private String fecha;
    private String nombreCliente;

    public int getIdCarrito() {
        return idCarrito;
    }

    public void setIdCarrito(int idCarrito) {
        this.idCarrito = idCarrito;
    }



    public int getIdCliente() {
        return idCliente;
    }

    public Carrito() {
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
    public String getNombreCliente() {
        return nombreCliente;
    }

    public Carrito(int idCarrito, int idCliente, String fecha) {
        this.idCarrito = idCarrito;
        this.idCliente = idCliente;
        this.fecha = fecha;
    }

    public void setNombreCliente(String nombreCliente) {
        this.nombreCliente=nombreCliente;
    }
}
