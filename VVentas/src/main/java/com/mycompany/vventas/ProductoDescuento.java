/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vventas;

/**
 *
 * @author juanc
 */
class ProductoDescuento extends Producto {
    private final double descuento;

    public ProductoDescuento(String nombre, double precio, double descuento) {
        super(nombre, precio);
        this.descuento = descuento;
    }

    @Override
    public double calcularPrecio() {
        return precio - descuento;
    }
}

