package ort.da.facturas.modelo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class Proveedor {

    @Getter
    private String nombre;

    @Getter
    private List<Producto> productos;

    public Proveedor(String nombre) {
        productos = new ArrayList<Producto>();
        this.nombre = nombre;
    }

    public void agregar(Producto nuevoProducto){
        productos.add(nuevoProducto);
    }

    @Override
    public String toString() {
        return "Proveedor [nombre=" + nombre + ", cantidadProductos=" + productos.size() + "]";
    }
}
