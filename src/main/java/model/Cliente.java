package model;

import java.util.ArrayList;

public abstract class Cliente {
    private String nombre;
    private String cedula;
    private String direccion;
    private double descuento;
    private ArrayList<Factura> listaFacturas;
    private Tienda ownedByTienda;

    public Cliente(String nombre, String cedula, String direccion, double descuento) {
        if(nombre.isEmpty() || direccion.isEmpty()){
            throw new IllegalArgumentException("El nombre o la direccion no pueden estar vacios");
        }
        this.nombre = nombre;
        this.cedula = cedula;
        this.direccion = direccion;
        this.descuento = descuento;
        this.listaFacturas = new ArrayList<>();
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
        this.descuento = descuento;
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(ArrayList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCedula() {
        return cedula;
    }

    public void setCedula(String cedula) {
        this.cedula = cedula;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public abstract double descuento(double total);
}
