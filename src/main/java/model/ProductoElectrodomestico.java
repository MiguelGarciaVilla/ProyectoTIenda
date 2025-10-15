package model;


public class ProductoElectrodomestico extends Producto {
    private int garantia;

    public ProductoElectrodomestico(String codigo, String nombre, double precioUnitario, int garantia) {
        super(codigo, nombre, precioUnitario);
        this.garantia = garantia;
    }

    public int getGarantia() {
        return garantia;
    }

    public void setGarantia(int garantia) {
        this.garantia = garantia;
    }
}
