package ort.da.facturas.modelo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class ServicioFacturas {

    private static ServicioFacturas instancia;

    @Getter
    private List<Factura> facturas;

    public static ServicioFacturas getInstancia() {
        if (instancia == null) {
            instancia = new ServicioFacturas();
        }
        return instancia;
    }

    private ServicioFacturas() {
        facturas = new ArrayList<Factura>();
    }

    public void agregar(Factura nuevaFactura) {
        facturas.add(nuevaFactura);
    }
}
