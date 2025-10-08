/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class ProductoModel {
    private String id;
    private String nombre;
    private double precio;

    public ProductoModel(String id, String nombre, double precio) {
        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
    }

    public String getId() {
        return id;
    }

    public String getDatos() {
        return id + " - " + nombre + ": $" + precio;
    }

    public double getPrecio() {
        return precio;
    }
}
