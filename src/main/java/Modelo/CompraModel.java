/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;


public class CompraModel {
    private CarritoModel carrito;
    private TarjetaModel tarjeta;

    public CompraModel() {
        this.carrito = new CarritoModel();
        this.tarjeta = null;
    }

    public void setTarjeta(TarjetaModel tarjeta) {
        this.tarjeta = tarjeta;
    }

    public CarritoModel getCarrito() {
        return carrito;
    }

    public TarjetaModel getTarjeta() {
        return tarjeta;
    }

    public String generarTicket() {
        StringBuilder sb = new StringBuilder();
        double subtotal = carrito.calcularTotal();
        double iva = subtotal * 0.16;
        double totalConIva = subtotal + iva;

        sb.append("----- Ticket de Compra -----\n");
        for (ItemCarritoModel item : carrito.getItems()) {
            sb.append(item.getProducto().getDatos())
              .append(" x ").append(item.getCantidad())
              .append(" = $").append(String.format("%.2f", item.getSubtotal()))
              .append("\n");
        }
        sb.append("Subtotal: $").append(String.format("%.2f", subtotal)).append("\n");
        sb.append("IVA (16%): $").append(String.format("%.2f", iva)).append("\n");
        sb.append("Total: $").append(String.format("%.2f", totalConIva)).append("\n");

        if (tarjeta != null) {
            sb.append("Pagado con tarjeta terminación: ")
              .append(tarjeta.validarDatos() ? tarjeta.getNumero() : "Datos inválidos")
              .append("\n");
        }
        sb.append("------------------------------");
        return sb.toString();
    }
}
