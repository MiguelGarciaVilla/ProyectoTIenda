package model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Factura {
    private String numero;
    private LocalDate fecha;
    private double total;
    private Cliente cliente;
    private ArrayList<DetalleFactura> listaDetalleFacturas;
    private Tienda ownedByTienda;

    public Factura(String numero, LocalDate fecha, Cliente cliente) {
        this.numero = numero;
        this.fecha = fecha;
        this.total = 0;
        this.cliente = cliente;
        this.listaDetalleFacturas = new ArrayList<>();
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public ArrayList<DetalleFactura> getListaDetalleFacturas() {
        return listaDetalleFacturas;
    }

    public void setListaDetalleFacturas(ArrayList<DetalleFactura> listaDetalleFacturas) {
        this.listaDetalleFacturas = listaDetalleFacturas;
    }

    public String generarFactura(){
        String resultado = "Factura: "+numero+"\nFecha: "+fecha+"\nSeñor@ "+cliente.getNombre()+" identificado con cedula:"+cliente.getCedula()+"\nSu factura contiene los siguientes productos:";
        for(DetalleFactura detalleFactura: listaDetalleFacturas){
            resultado+= "\n"+ detalleFactura.getProducto().getNombre()+ "("+detalleFactura.getCantidad()+")";
        }
        return  resultado;
    }

    public double totalAPagar(){
        double total= 0;
        for(DetalleFactura detalleFactura: listaDetalleFacturas){
            total+= (detalleFactura.getProducto().getPrecioUnitario())*detalleFactura.getCantidad();
        }
        total= total - cliente.descuento(total);
        return total;
    }

}
