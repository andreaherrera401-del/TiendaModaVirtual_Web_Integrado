package com.tiendamoda.entity;

public class Envio {
    private int idEnvio;
    private int idPedido;
    private String direccion;
    private String fechaEnvio;
    private String estado;

    public Envio() {
    }

    public Envio(int idEnvio, int idPedido, String direccion, String fechaEnvio, String estado) {
        this.idEnvio = idEnvio;
        this.idPedido = idPedido;
        this.direccion = direccion;
        this.fechaEnvio = fechaEnvio;
        this.estado = estado;
    }

    public int getIdEnvio() {
        return idEnvio;
    }

    public void setIdEnvio(int idEnvio) {
        this.idEnvio = idEnvio;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(String fechaEnvio) {
        this.fechaEnvio = fechaEnvio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
}
