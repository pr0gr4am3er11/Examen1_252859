/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class ItemCarritoModel {
    private ProductoModel producto;
    private int cantidad;

    public ItemCarritoModel(ProductoModel producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double getSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public ProductoModel getProducto() {
        return producto;
    }

    public int getCantidad() {
        return cantidad;
    }
}
