package ort.da.facturas.modelo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class Factura {

    @Getter
    private Cliente cliente;

    @Getter
    private List<LineaFactura> lineas;

    public Factura(Cliente cliente) {
        lineas = new ArrayList<LineaFactura>();
        this.cliente = cliente;
    }

    public void agregar(int cantidad, Producto producto){
        lineas.add(new LineaFactura(producto, cantidad));
    }

    @Override
    public String toString() {
        return "Factura [cliente=" + cliente + ", lineas=" + lineas + "]";
    }
}
