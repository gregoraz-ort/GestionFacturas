# Diagrama de clases

```mermaid
classDiagram

class PracticoExpertoControlador {
  +productoMasBarato(): ProductoDto
  +clienteComproProducto(posCliente: int, posProducto: int): boolean
}

class Cliente {
  +Cliente(nombre: String)
  +getNombre(): String
  +setNombre(nombre: String): void
}

class Factura {
  +Factura(cliente: Cliente)
  +getCliente(): Cliente
  +getLineas(): List~LineaFactura~
  +agregar(cantidad: int, producto: Producto): void
}

class LineaFactura {
  +LineaFactura(producto: Producto, cantidad: int)
  +getProducto(): Producto
  +getCantidad(): int
  +setCantidad(cantidad: int): void
}

class Producto {
  +Producto(nombre: String, precio: int, unidades: int, proveedor: Proveedor)
  +getNombre(): String
  +setNombre(nombre: String): void
  +getPrecio(): int
  +setPrecio(precio: int): void
  +getUnidades(): int
  +setUnidades(unidades: int): void
  +getProveedor(): Proveedor
  +setProveedor(proveedor: Proveedor): void
}

class Proveedor {
  +Proveedor(nombre: String)
  +getNombre(): String
  +getProductos(): List~Producto~
  +agregar(nuevoProducto: Producto): void
}

class ServicioClientes {
  +getInstancia(): ServicioClientes
  +getClientes(): List~Cliente~
  +agregar(nuevoCliente: Cliente): void
}

class ServicioFacturas {
  +getInstancia(): ServicioFacturas
  +getFacturas(): List~Factura~
  +agregar(nuevaFactura: Factura): void
}

class ServicioStock {
  +getInstancia(): ServicioStock
  +getProductos(): List~Producto~
  +getProveedores(): List~Proveedor~
  +agregar(nuevoProducto: Producto): void
  +agregar(nuevoProveedor: Proveedor): void
  +productoMasBarato(): Producto
}

Factura "1" *-- "1..*" LineaFactura : lineas
Factura "1" --> "1" Cliente : cliente
LineaFactura "1" --> "1" Producto : producto
Producto "1" --> "1" Proveedor : proveedor
Proveedor "1" o-- "0..*" Producto : productos

ServicioClientes "1" o-- "0..*" Cliente : clientes
ServicioFacturas "1" o-- "0..*" Factura : facturas
ServicioStock "1" o-- "0..*" Producto : productos
ServicioStock "1" o-- "0..*" Proveedor : proveedores

PracticoExpertoControlador ..> ServicioStock : usa
PracticoExpertoControlador ..> ServicioClientes : usa
PracticoExpertoControlador ..> ServicioFacturas : usa
```
