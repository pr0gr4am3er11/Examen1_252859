/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


import java.util.ArrayList;
import java.util.List;

public class CarritoModel {
    private List<ItemCarritoModel> items = new ArrayList<>();

    public void agregarItem(ProductoModel producto, int cantidad) {
        items.add(new ItemCarritoModel(producto, cantidad));
    }

    public double calcularTotal() {
        double total = 0.0;
        for (ItemCarritoModel item : items) {
            total += item.getSubtotal();
        }
        return total;
        
    }
    
    public void vaciarCarrito() {
    items.clear();
}


    public List<ItemCarritoModel> getItems() {
        return items;
    }
}
