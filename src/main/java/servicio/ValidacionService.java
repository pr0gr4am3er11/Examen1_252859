/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package servicio;

public class ValidacionService {
    public boolean validarProducto(String id) {
        return id != null && !id.isEmpty();
    }
    public boolean validarCantidad(int cantidad) {
        return cantidad > 0;
    }
    public boolean validarTarjeta(String numero, String banco, String ciudad) {
        boolean numeroValido = numero != null && numero.matches("\\d{16}");
        boolean bancoValido = banco != null && banco.matches("[a-zA-ZáéíóúÁÉÍÓÚÜüñÑ ]+");
        boolean ciudadValida = ciudad != null && !ciudad.isEmpty();
        return numeroValido && bancoValido && ciudadValida;
    }
}
