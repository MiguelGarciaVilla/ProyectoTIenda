package app;

import model.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class App {

    public static void main(String[] args) {
        Tienda tienda= new Tienda("1092495", "Calle 2","MiniMarket");
        Cliente juan= new ClienteFrecuente("Juan", "10929854", "Calle 1", 0.1, 10);
        tienda.registrarCliente(juan);
        Producto manzana= new ProductoAlimenticio("0001", "Manzana", 5000, LocalDate.of(2025, 8, 25));
        Producto licuadora= new ProductoElectrodomestico("0002", "Licuadora", 100000, 12);
        tienda.registrarProducto(manzana);
        tienda.registrarProducto(licuadora);
        Factura factura= new Factura("0001", LocalDate.now(), juan);
        DetalleFactura detalleManzana= new DetalleFactura(2, manzana);
        DetalleFactura detalleLicuadora= new DetalleFactura(2, licuadora);
        ArrayList<DetalleFactura> detalles= new ArrayList<>();
        detalles.add(detalleLicuadora);
        detalles.add(detalleManzana);
        factura.setListaDetalleFacturas(detalles);

        System.out.println(factura.generarFactura());

        System.out.println("\nTotal: "+factura.totalAPagar());





    }
}
