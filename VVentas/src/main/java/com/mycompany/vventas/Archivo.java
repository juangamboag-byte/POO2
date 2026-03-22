/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.vventas;

/**
 *
 * @author juanc
 */
import java.io.FileWriter;
import java.io.IOException;

class Archivo {

    public static void guardarVenta(String texto) {
        try {
            try (FileWriter writer = new FileWriter("ventas.txt", true)) {
                writer.write(texto + "\n");
            }
        } catch (IOException e) {
            System.out.println("Error al guardar");
        }
    }
}
