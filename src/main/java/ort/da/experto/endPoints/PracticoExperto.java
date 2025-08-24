/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ort.da.experto.endPoints;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import ort.da.experto.dto.ProductoDto;
import ort.da.facturas.modelo.Cliente;
import ort.da.facturas.modelo.SistemaClientes;
import ort.da.facturas.modelo.SistemaStock;
import ort.da.facturas.modelo.Producto;

/**
 *
 * @author PC
 */
@RestController
@RequestMapping("/experto")

public class PracticoExperto {


    @GetMapping("/ejercicio2_1")
    public ProductoDto productoMasBarato(){

        Producto producto = SistemaStock.getInstancia().productoMasBarato();
        return new ProductoDto(producto);
    }
    @PostMapping("/ejercicio2_2")
    public Boolean clienteComproProducto(@RequestParam int posCliente,@RequestParam int posProducto){
    
        Cliente cliente = SistemaClientes.getInstancia().getClientes().get(posCliente);
        Producto producto = SistemaStock.getInstancia().getProductos().get(posProducto);
        
        System.out.println("Cliente:" + cliente.toString());
        System.out.println("Producto:" + producto.toString());
        
        //continua...
        return false; //cambiar por lo que corresponda...
    }
   
    
}
