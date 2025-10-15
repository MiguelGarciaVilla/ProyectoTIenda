package model;


public class ClienteFrecuente extends Cliente {
    private int puntos;

    public ClienteFrecuente(String nombre, String cedula, String direccion, double descuento, int puntos) {
        super(nombre, cedula, direccion, descuento);
        this.puntos = puntos;
    }

    public int getPuntos() {
        return puntos;
    }

    public void setPuntos(int puntos) {
        this.puntos = puntos;
    }

    public double descuento(double total){
        return total*super.getDescuento();
    }
}
