/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vista;

import Modelo.ItemCarritoModel;
import Modelo.ProductoModel;
import Modelo.TarjetaModel;
import java.util.List;
import java.util.Scanner;

public class CompraProductoView {
    public void mostrarListaProductos(List<ProductoModel> listaProductos) {
        System.out.println("Lista de productos disponibles:");
        for (ProductoModel producto : listaProductos) {
           System.out.println(producto.getDatos());

        }
    }

    public String recibirIdProducto() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese el ID del producto: ");
        return scanner.nextLine();
    }

    public int recibirCantidad() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Ingrese la cantidad: ");
        return scanner.nextInt();
    }

    public void mostrarProductosSeleccionados(List<ItemCarritoModel> listaItems) {
        System.out.println("Productos seleccionados:");
        for (ItemCarritoModel item : listaItems) {
            System.out.println(item.getProducto().getDatos() + " x " + item.getCantidad() + " = $" + item.getSubtotal());
        }
    }

    
  public TarjetaModel solicitarDatosTarjeta() {
    Scanner scanner = new Scanner(System.in);

    String numero;
    while (true) {
        System.out.print("Ingrese número de tarjeta (16 dígitos): ");
        numero = scanner.nextLine();
        if (!numero.matches("\\d+")) {
            mostrarError("La tarjeta solo debe contener números.");
            continue;
        }
        if (numero.length() != 16) {
            mostrarError("La tarjeta debe tener exactamente 16 números.");
            continue;
        }
        break;
    }

    String banco;
    while (true) {
        System.out.print("Ingrese banco (solo letras): ");
        banco = scanner.nextLine();
        if (!banco.matches("[a-zA-ZáéíóúÁÉÍÓÚÜüñÑ ]+")) {
            mostrarError("El banco solo debe contener letras.");
            continue;
        }
        if (banco.isEmpty()) {
            mostrarError("El banco no puede estar vacío.");
            continue;
        }
        break;
    }

    System.out.print("Ingrese ciudad: ");
    String ciudad = scanner.nextLine();

    return new TarjetaModel(numero, banco, ciudad);
}

  
    public void mostrarTicketCompra(String ticket) {
        System.out.println(ticket);
    }

    public void mostrarError(String mensaje) {
        System.out.println("Error: " + mensaje);
    }
}
