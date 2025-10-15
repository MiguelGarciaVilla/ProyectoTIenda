package model;


public class ClienteCorporativo extends Cliente{
    private String nit;

    public ClienteCorporativo(String nombre, String cedula, String direccion, double descuento, String nit) {
        super(nombre, cedula, direccion, descuento);
        this.nit = nit;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public double descuento(double total){
        return total*super.getDescuento();
    }
}