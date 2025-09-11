package org.example;

import java.util.Scanner;

public class Empleado {
    private String id;
    private String nombre;
    private String rol;
    private double salario;

    public Empleado(String id, String nombre, String rol, double salario) {
        this.id = id;
        this.nombre = nombre;
        this.rol = rol;
        this.salario = salario;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getRol() { return rol; }
    public double getSalario() { return salario; }

    public void setSalario(double salario) { this.salario = salario; }

    public static Empleado crearEmpleado() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese el ID del empleado:");
        String id = scanner.nextLine();
        System.out.println("Ingrese el nombre del empleado:");
        String nombre = scanner.nextLine();
        System.out.println("Ingrese el rol del empleado:");
        String rol = scanner.nextLine();
        System.out.println("Ingrese el salario del empleado:");
        double salario = scanner.nextDouble();
        return new Empleado(id, nombre, rol, salario);
    }

    @Override
    public String toString() {
        return nombre + " (" + rol + ") - Salario: $" + salario;
    }
}
