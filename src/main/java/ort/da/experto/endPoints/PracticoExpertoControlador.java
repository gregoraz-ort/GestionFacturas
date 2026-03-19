package ort.da.experto.endPoints;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ort.da.experto.dto.ProductoDto;
import ort.da.facturas.modelo.Cliente;
import ort.da.facturas.modelo.ServicioClientes;
import ort.da.facturas.modelo.ServicioStock;
import ort.da.facturas.modelo.Producto;

@RestController
@RequestMapping("/facturas")
public class PracticoExpertoControlador {

    @GetMapping("/pmb")
    public ProductoDto productoMasBarato() {

        Producto producto = ServicioStock.getInstancia().productoMasBarato();
        return new ProductoDto(producto);
    }

    @GetMapping("/ccp")
    public boolean clienteComproProducto(@RequestParam int posCliente, @RequestParam int posProducto) {

        Cliente cliente = ServicioClientes.getInstancia().getClientes().get(posCliente);
        Producto producto = ServicioStock.getInstancia().getProductos().get(posProducto);

        System.out.println(cliente);
        System.out.println(producto);

        // Continua...
        return false; // cambiar por lo que corresponda...
    }

}
