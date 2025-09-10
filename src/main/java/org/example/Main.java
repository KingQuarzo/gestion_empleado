package org.example;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    static final String MENU_OPCIONES = """
            1. Agregar articulo
            2. Eliminar articulo
            3. Listar articulos
            4. Buscar articulo
            5. Agregar empleado
            6. Eliminar empleado
            7. Listar empleados
            8. Buscar empleado
            9. Pagar nomina
            10. Salir
            """;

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

    public static void agregarEmpleado(Nomina nomina) {
        Empleado empleado = crearEmpleado();
        nomina.agregarEmpleado(empleado);
    }

    public static void main(String[] args) {
        // Crear administrador y la caja
        Caja caja1 = new Caja();
        Caja caja2 = new Caja(1000000);

        Empleado admin = new Empleado("E001", "Laura Sánchez", "Administrador", 2000000);
        Nomina nomina = new Nomina(admin, caja1);

        // Crear otros empleados
        Empleado cajero = new Empleado("E002", "Carlos Pérez", "Cajero", 1200000);
        Empleado vendedor = new Empleado("E003", "Ana López", "Vendedor", 1100000);


        // Agregar empleados al sistema
        nomina.agregarEmpleado(cajero);
        nomina.agregarEmpleado(vendedor);

        // Crea artículos
        Articulo art1 = new Articulo("A001", "Laptop", 1500, 5);
        Articulo art2 = new Articulo("A002", "Mouse", 20, 50);

        String opcion = ofrecerOpciones();

        while (!opcion.equals("10")) {
            switch (opcion) {
                case "1" -> System.out.println("Building");
                case "2" -> System.out.println("Building");
                case "3" -> System.out.println("Building");
                case "4" -> System.out.println("Building");
                case "5" -> agregarEmpleado(nomina);
                case "6" -> System.out.println("Building");
                case "7" -> nomina.listarEmpleados();
                default -> ofrecerOpciones();
            }
            opcion = ofrecerOpciones();
        }

    }

    public static String ofrecerOpciones() {
        System.out.println("\n\nBienvenido a la tienda :");
        System.out.println(MENU_OPCIONES);
        System.out.print("Seleccione una opcion: ");

        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}
