package model;

import java.time.LocalDate;

public class Transaccion{

    private String id;
    private double monto;
    private String categoria;
    private LocalDate fecha;
    private String tipo; 
    private String id_usuario;

   

    public Transaccion(String tipo, double monto, String categoria, String id_usuario) {
        this.tipo = tipo;
        this.monto = monto;
        this.categoria = categoria;
        this.id_usuario = id_usuario;
        this.fecha = LocalDate.now();

    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(double monto) {
        this.monto = monto;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

     public String getId_usuario() {
        return id_usuario;
    }

    public void setId_usuario(String id_usuario) {
        this.id_usuario = id_usuario;
    }

    

}