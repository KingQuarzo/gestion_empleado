package org.example;

import java.util.Scanner;

public class Articulo {
    private String codigo;
    private String nombre;
    private double precio;


    public Articulo(String codigo, String nombre, double precio) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.precio = precio;

    }
    public static Articulo crearArticulo() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el ID del articulo:");
        String id = scanner.nextLine();
        System.out.println("Ingrese el nombre del articulo:");
        String nombre = scanner.nextLine();
        System.out.println("Ingrese el precio del articulo:");
        double precio = scanner.nextDouble();
        return new Articulo(id, nombre, precio);
    }

    public String getCodigo() {
        return codigo;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "#" + codigo + " - " + nombre + " - $" + precio;
    }
}
