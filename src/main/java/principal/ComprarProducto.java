/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.comprarproducto;

import Controlador.CompraProductoController;
import vista.CompraProductoView;
import vista.MenuPrincipalView;


public class ComprarProducto {
    public static void main(String[] args) {
        MenuPrincipalView menu = new MenuPrincipalView();
        CompraProductoView vista = new CompraProductoView();
        CompraProductoController controller = new CompraProductoController(vista);

        boolean salir = false;
        while (!salir) {
            menu.mostrarMenu();
            int opcion = menu.recibirOpcion();

            switch (opcion) {
                case 1:
                    vista.mostrarListaProductos(controller.getProductosDisponibles());
                    break;
                case 2:
                    controller.iniciarCompra();
                    break;
                case 3:
                    System.out.println("Ver historial no implementado todavía.");
                    break;
                case 4:
                    System.out.println("Saliendo...");
                    salir = true;
                    break;
                default:
                    System.out.println("Opción no válida.");
                    break;
            }
        }
    }
}
