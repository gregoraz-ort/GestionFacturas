package ort.da.facturas.modelo;

import java.util.ArrayList;
import java.util.List;

import lombok.Getter;

public class ServicioClientes {

    private static ServicioClientes instancia;

    @Getter
    private List<Cliente> clientes;

    public static ServicioClientes getInstancia() {
        if (instancia == null) {
            instancia = new ServicioClientes();
        }
        return instancia;
    }

    private ServicioClientes() {
        clientes = new ArrayList<Cliente>();
    }

    public void agregar(Cliente nuevoCliente) {
        clientes.add(nuevoCliente);
    }
}
