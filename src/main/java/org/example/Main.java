package org.example;

import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // Crear administrador y la caja
        Caja caja = new Caja();
        Empleado admin = new Empleado("E001", "Laura Sánchez", "Administrador", 2000000);
        Nomina nomina = new Nomina(admin, caja);

        // Crear otros empleados
        Empleado cajero = new Empleado("E002", "Carlos Pérez", "Cajero", 1200000);
        Empleado vendedor = new Empleado("E003", "Ana López", "Vendedor", 1100000);

        // Agregar empleados al sistema
        nomina.agregarEmpleado(cajero);
        nomina.agregarEmpleado(vendedor);

        // Crea artículos
        Articulo art1 = new Articulo("A001", "Laptop", 1500, 5);
        Articulo art2 = new Articulo("A002", "Mouse", 20, 50);
        menu();
    }

    public static void menu(){
        System.out.println("Bienvenido al gestor de Caja y Nomina \n" +
                "1. Empleados \n" +
                "2. Productos \n" +
                "3. Caja \n" +
                "4. Nomina \n");
    }
}
