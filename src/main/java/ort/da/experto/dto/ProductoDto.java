package ort.da.experto.dto;

import lombok.Getter;
import ort.da.facturas.modelo.Producto;

public class ProductoDto {
    @Getter
    private String nombreProducto;

    @Getter
    private int precio;

    @Getter
    private int unidades;

    @Getter
    private String nombreProveedor;

    public ProductoDto(Producto producto) {
        nombreProducto = producto.getNombre();
        nombreProveedor = producto.getProveedor().getNombre();
        precio = producto.getPrecio();
        unidades = producto.getUnidades();
    }
}
