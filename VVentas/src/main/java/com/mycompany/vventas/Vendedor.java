/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vventas;

/**
 *
 * @author juanc
 */
class Vendedor extends Persona {

    public Vendedor(String nombre, String id) {
        super(nombre, id);
    }

    @Override
    public String getRol() {
        return "Vendedor";
    }
}
