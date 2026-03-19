package ort.da.facturas.modelo;

import lombok.Getter;
import lombok.Setter;

public class LineaFactura {

    @Getter
    private Producto producto;

    @Getter
    @Setter
    private int cantidad;

    public LineaFactura(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    @Override
    public String toString() {
        return "LineaFactura [producto=" + producto + ", cantidad=" + cantidad + "]";
    }
}
