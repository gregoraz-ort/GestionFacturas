package ort.da.facturas.modelo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class ServicioStock {

    private static ServicioStock instancia;

    @Getter
    private List<Producto> productos;

    @Getter
    private List<Proveedor> proveedores;

    public static ServicioStock getInstancia() {
        if (instancia == null) {
            instancia = new ServicioStock();
        }
        return instancia;
    }

    private ServicioStock() {
        productos = new ArrayList<Producto>();
        proveedores = new ArrayList<Proveedor>();
    }

    public void agregar(Producto nuevoProducto) {
        productos.add(nuevoProducto);
        nuevoProducto.agregarAProveedor();
    }

    public void agregar(Proveedor nuevoProveedor) {
        proveedores.add(nuevoProveedor);
    }

    public Producto productoMasBarato() {
        Producto masBarato = null;

        for (Producto p : productos) {
            if (masBarato == null)
                masBarato = p;
            else if (p.getPrecio() < masBarato.getPrecio())
                masBarato = p;
        }

        return masBarato;
    }
}
