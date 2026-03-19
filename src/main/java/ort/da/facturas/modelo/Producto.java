package ort.da.facturas.modelo;

import lombok.Getter;
import lombok.Setter;

public class Producto {
    @Getter
    @Setter
    private String nombre;

    @Getter
    @Setter
    private int precio;

    @Getter
    @Setter
    private int unidades;

    @Getter
    @Setter
    private Proveedor proveedor;

    public Producto(String nombre, int precio, int unidades, Proveedor proveedor) {
        this.nombre = nombre;
        this.precio = precio;
        this.unidades = unidades;
        this.proveedor = proveedor;
    }

    protected void agregarAProveedor() {
        proveedor.agregar(this);
    }

    @Override
    public String toString() {
        return "Producto [nombre=" + nombre + ", precio=" + precio + ", unidades=" + unidades + ", proveedor="
                + proveedor + "]";
    }
}
