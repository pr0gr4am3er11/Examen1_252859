/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controlador;


import Modelo.CompraModel;
import Modelo.ProductoModel;
import Modelo.TarjetaModel;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import servicio.ValidacionService;
import vista.CompraProductoView;

public class CompraProductoController {
    private CompraModel modeloCompra;
    private CompraProductoView vista;
    private ValidacionService servicio;

    
     private List<ProductoModel> productosDisponibles;
    
    public List<ProductoModel> getProductosDisponibles() {
    return productosDisponibles;
}
    
 
    public CompraProductoController(CompraProductoView vista) {
        this.vista = vista;
        this.modeloCompra = new CompraModel();
        this.servicio = new ValidacionService();

        productosDisponibles = new ArrayList<>();
        productosDisponibles.add(new ProductoModel("001", "Laptop", 12000));
        productosDisponibles.add(new ProductoModel("002", "Mouse", 200));
        productosDisponibles.add(new ProductoModel("003", "Teclado", 500));
    }

   public void iniciarCompra() {
    modeloCompra.getCarrito().vaciarCarrito();
    boolean agregarMas = true;
    Scanner scanner = new Scanner(System.in);

    while (agregarMas) {
        vista.mostrarListaProductos(productosDisponibles);
        System.out.print("Ingrese el ID del producto (o escriba 'CANCELAR' para cancelar la compra): ");
        String id = scanner.nextLine();

        if ("CANCELAR".equalsIgnoreCase(id)) {
            modeloCompra.getCarrito().vaciarCarrito();
            vista.mostrarError("La compra ha sido cancelada.");
            return;
        }

        ProductoModel productoSel = null;
        for (ProductoModel p : productosDisponibles) {
            if (p.getId().equals(id)) {
                productoSel = p;
                break;
            }
        }
        if (productoSel == null) {
            vista.mostrarError("ID de producto no válido.");
            continue;
        }

        int cantidad = vista.recibirCantidad();
        if (!servicio.validarCantidad(cantidad)) {
            vista.mostrarError("Cantidad inválida.");
            continue;
        }
        modeloCompra.getCarrito().agregarItem(productoSel, cantidad);

        vista.mostrarProductosSeleccionados(modeloCompra.getCarrito().getItems());

        System.out.print("¿Desea agregar otro producto? (S/N): ");
        String respuesta = scanner.next();
        scanner.nextLine(); 
        agregarMas = respuesta.equalsIgnoreCase("S");
    }

    TarjetaModel tarjeta = vista.solicitarDatosTarjeta();

    if (!servicio.validarTarjeta(tarjeta.getNumero(), tarjeta.getBanco(), tarjeta.getCiudad())) {
        vista.mostrarError("Tarjeta inválida");
        return;
    }
    modeloCompra.setTarjeta(tarjeta);

    String ticket = modeloCompra.generarTicket();
    vista.mostrarTicketCompra(ticket);
    modeloCompra.getCarrito().vaciarCarrito();
}
}