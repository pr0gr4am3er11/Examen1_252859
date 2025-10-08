/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

import java.util.Scanner;

public class TarjetaModel {
    private String numero;
    private String banco;
    private String ciudad;

    public TarjetaModel(String numero, String banco, String ciudad) {
        this.numero = numero;
        this.banco = banco;
        this.ciudad = ciudad;
    }

    public boolean validarDatos() {
        boolean numeroValido = numero != null && numero.matches("\\d{16}");
        boolean bancoValido = banco != null && banco.matches("[a-zA-ZáéíóúÁÉÍÓÚÜüñÑ ]+");
        boolean ciudadValida = ciudad != null && !ciudad.isEmpty();
        return numeroValido && bancoValido && ciudadValida;
    }

    public String getNumero() {
        return numero;
    }

    public String getBanco() {
        return banco;
    }

    public String getCiudad() {
        return ciudad;
    }
}
