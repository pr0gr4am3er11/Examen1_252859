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

public class MenuPrincipalView {
    public void mostrarMenu() {
        System.out.println("Seleccione una opción:");
        System.out.println("1. Ver catálogo");
        System.out.println("2. Comprar Producto");
        System.out.println("3. Ver historial");
        System.out.println("4. Salir");
    }

    public int recibirOpcion() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("\nEntrada del usuario: ");
        return scanner.nextInt();
    }
}


