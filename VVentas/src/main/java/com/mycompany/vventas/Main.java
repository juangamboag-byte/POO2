/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.vventas;

/**
 *
 * @author juanc
 */
import java.util.ArrayList;
import java.util.Scanner;


public class Main {

    static ArrayList<Producto> productos = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int opcion;

        do {
            System.out.println("\n=== SISTEMA DE VENTAS ===");
            System.out.println("1. Agregar producto");
            System.out.println("2. Ver productos");
            System.out.println("3. Crear venta");
            System.out.println("4. Salir");
            System.out.print("Seleccione: ");

            opcion = sc.nextInt();

            switch (opcion) {
                case 1 -> agregarProducto();
                case 2 -> mostrarProductos();
                case 3 -> crearVenta();
                case 4 -> System.out.println("Adiós...");
                default -> System.out.println("Opción inválida");
            }

        } while (opcion != 4);
    }

    // =========================

    public static void agregarProducto() {
        sc.nextLine(); // limpiar buffer

        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Precio: ");
            double precio = sc.nextDouble();

            System.out.print("¿Tiene descuento? (1=Sí / 0=No): ");
            int op = sc.nextInt();

            Producto p;

            if (op == 1) {
                System.out.print("Valor descuento: ");
                double descuento = sc.nextDouble();
                p = new ProductoDescuento(nombre, precio, descuento);
            } else {
                p = new Producto(nombre, precio);
            }

            productos.add(p);
            System.out.println("Producto agregado correctamente");

        } catch (Exception e) {
            System.out.println("Error en la entrada de datos");
            sc.nextLine(); // limpiar error
        }
    }

    // =========================

    public static void mostrarProductos() {
        if (productos.isEmpty()) {
            System.out.println("No hay productos");
            return;
        }

        int i = 1;
        for (Producto p : productos) {
            System.out.println(i + ". " + p.nombre + " - $" + p.calcularPrecio());
            i++;
        }
    }

    // =========================

    public static void crearVenta() {

        if (productos.isEmpty()) {
            System.out.println("No hay productos disponibles");
            return;
        }

        Venta venta = new Venta();

        int opcion;

        do {
            mostrarProductos();
            System.out.print("Seleccione producto (0 para terminar): ");
            opcion = sc.nextInt();

            if (opcion > 0 && opcion <= productos.size()) {
                venta.agregarProducto(productos.get(opcion - 1));
                System.out.println("Producto agregado a la venta");
            }

        } while (opcion != 0);

        double total = venta.calcularTotal();
        System.out.println("TOTAL A PAGAR: $" + total);

        Archivo.guardarVenta("Venta total: $" + total);
    }
}