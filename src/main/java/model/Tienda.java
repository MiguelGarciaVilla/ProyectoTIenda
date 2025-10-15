package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

public class Tienda {
    private String nit;
    private String direccion;
    private String nombre;
    private ArrayList<Producto> listaProductos;
    private ArrayList<Cliente> listaClientes;
    private ArrayList<Factura> listaFacturas;

    public Tienda(String nit, String direccion, String nombre) {
        this.nit = nit;
        this.direccion = direccion;
        this.nombre = nombre;
        this.listaProductos = new ArrayList<>();
        this.listaClientes = new ArrayList<>();
        this.listaFacturas = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getNit() {
        return nit;
    }

    public void setNit(String nit) {
        this.nit = nit;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public ArrayList<Producto> getListaProductos() {
        return listaProductos;
    }

    public void setListaProductos(ArrayList<Producto> listaProductos) {
        this.listaProductos = listaProductos;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }

    public void setListaClientes(ArrayList<Cliente> listaClientes) {
        this.listaClientes = listaClientes;
    }

    public ArrayList<Factura> getListaFacturas() {
        return listaFacturas;
    }

    public void setListaFacturas(ArrayList<Factura> listaFacturas) {
        this.listaFacturas = listaFacturas;
    }


    //CRUD
    public Optional<Producto> buscarProducto(String codigo) {
        return listaProductos.stream().filter(p -> p.getCodigo().equals(codigo)).findFirst();
    }
    public Optional<Cliente> buscarCliente(String cedula) {
        return listaClientes.stream().filter(p -> p.getCedula().equals(cedula)).findFirst();
    }
    public Optional<Factura> buscarFactura(String numero) {
        return listaFacturas.stream().filter(p -> p.getNumero().equals(numero)).findFirst();
    }
    public String registrarProducto(Producto producto) {
        String mensaje = "El producto ya se encuentra registrado";
        if (buscarProducto(producto.getCodigo()).isEmpty()) {
            listaProductos.add(producto);
            mensaje = "Producto registrada correctamente";
        }
        return mensaje;
    }
    public String registrarCliente(Cliente cliente) {
        String mensaje = "El cliente ya se encuentra registrado";
        if (buscarProducto(cliente.getCedula()).isEmpty()) {
            listaClientes.add(cliente);
            mensaje = "Cliente registrada correctamente";
        }
        return mensaje;
    }
    public String registrarFactura(Factura factura) {
        String mensaje = "La factura ya se encuentra registrada";
        if (buscarFactura(factura.getNumero()).isEmpty()) {
            listaFacturas.add(factura);
            mensaje = "Factura registrada correctamente";
        }
        return mensaje;
    }

    public String eliminarProducto(Producto producto) {
        return buscarProducto(producto.getCodigo()).map(p -> {
            listaProductos.remove(producto);
            return "Producto eliminado correctamente";
        }).orElse("Producto no encontrado en el sistema");
    }

    public String eliminarCliente(Cliente cliente) {
        return buscarCliente(cliente.getCedula()).map(c -> {
            listaClientes.remove(cliente);
            return "Cliente eliminado correctamente";
        }).orElse("Cliente no encontrado en el sistema");
    }

    public String eliminarFactura(Factura factura) {
        return buscarFactura(factura.getNumero()).map(f -> {
            listaFacturas.remove(factura);
            return "Factura eliminado correctamente";
        }).orElse("Factura no encontrado en el sistema");
    }

    public String actualizarProducto(Producto producto, Producto productoActualizado) {
        String resultado = "Producto no encontrado en el sistema";
        if (buscarProducto(producto.getCodigo()).isPresent()) {
            if (producto instanceof ProductoAlimenticio) {
                ProductoAlimenticio productoAlimenticio = (ProductoAlimenticio) producto;
                ProductoAlimenticio productoAlimenticioAct = (ProductoAlimenticio) productoActualizado;
                productoAlimenticio.setCodigo(productoAlimenticioAct.getCodigo());
                productoAlimenticio.setNombre(productoAlimenticioAct.getNombre());
                productoAlimenticio.setPrecioUnitario(productoAlimenticioAct.getPrecioUnitario());
                productoAlimenticio.setListaDetalleFacturas(productoAlimenticioAct.getListaDetalleFacturas());
                productoAlimenticio.setFechaVencimiento(productoAlimenticioAct.getFechaVencimiento());
                resultado = "Producto actualizado correctamente";
            } else if (producto instanceof ProductoElectrodomestico) {
                ProductoElectrodomestico productoElectrodomestico = (ProductoElectrodomestico) producto;
                ProductoElectrodomestico productoElectrodomesticoAct = (ProductoElectrodomestico) productoActualizado;
                productoElectrodomestico.setCodigo(productoElectrodomesticoAct.getCodigo());
                productoElectrodomestico.setNombre(productoElectrodomesticoAct.getNombre());
                productoElectrodomestico.setPrecioUnitario(productoElectrodomesticoAct.getPrecioUnitario());
                productoElectrodomestico.setListaDetalleFacturas(productoElectrodomesticoAct.getListaDetalleFacturas());
                productoElectrodomestico.setGarantia(productoElectrodomesticoAct.getGarantia());
                resultado = "Producto actualizado correctamente";
            }
        }
        return resultado;
    }
    public String actualizarCliente(Cliente cliente, Cliente clienteActualizado) {
        String resultado = "Cliente no encontrado en el sistema";
        if (buscarCliente(cliente.getCedula()).isPresent()) {
            if (cliente instanceof ClienteCorporativo) {
                ClienteCorporativo corporativo = (ClienteCorporativo) cliente;
                ClienteCorporativo corporativoAct = (ClienteCorporativo) clienteActualizado;
                corporativo.setCedula(corporativoAct.getCedula());
                corporativo.setNombre(corporativoAct.getNombre());
                corporativo.setDireccion(corporativoAct.getDireccion());
                corporativo.setDescuento(corporativoAct.getDescuento());
                corporativo.setListaFacturas(corporativoAct.getListaFacturas());
                corporativo.setNit(corporativoAct.getNit());
                resultado = "Cliente actualizado correctamente";
            } else if (cliente instanceof ClienteFrecuente) {
                ClienteFrecuente frecuente = (ClienteFrecuente) cliente;
                ClienteFrecuente frecuenteAct = (ClienteFrecuente) clienteActualizado;
                frecuente.setCedula(frecuenteAct.getCedula());
                frecuente.setNombre(frecuenteAct.getNombre());
                frecuente.setDireccion(frecuenteAct.getDireccion());
                frecuente.setDescuento(frecuenteAct.getDescuento());
                frecuente.setListaFacturas(frecuenteAct.getListaFacturas());
                frecuente.setPuntos(frecuenteAct.getPuntos());
                resultado = "Cliente actualizado correctamente";
            }
        }
        return resultado;
    }

    public String actualizarFactura(Factura factura, Factura facturaActualizada) {
        String resultado = "Factura no encontrada en el sistema";
        if (buscarFactura(factura.getNumero()).isPresent()) {
            factura.setNumero(facturaActualizada.getNumero());
            factura.setFecha(facturaActualizada.getFecha());
            factura.setTotal(facturaActualizada.getTotal());
            factura.setCliente(facturaActualizada.getCliente());
            factura.setListaDetalleFacturas(facturaActualizada.getListaDetalleFacturas());
            resultado = "Factura actualizada correctamente";
        }
        return resultado;
    }








}
