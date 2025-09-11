package org.example;

import java.util.Scanner;

public class Main {

    static final String MENU_OPCIONES = """
            1. Agregar articulo
            2. Eliminar articulo
            3. Listar inventario
            4. Buscar articulo
            5. Listar historial de ventas
            6. Agregar empleado
            7. Eliminar empleado
            8. Listar empleados
            9. Buscar empleado
            10. Pagar nomina
            11. Pagar nomina total
            12. Agregar articulo a carrito
            13. Eliminar articulo de carrito
            14. Listar articulos de carrito
            15. Buscar articulo en carrito
            16. Vender
            17. Salir
            """;

    public static void main(String[] args) {

        String opcion = ofrecerOpciones();
        Caja caja = new Caja();
        Venta venta = new Venta();

        Nomina nomina = new Nomina(caja);
        while (!opcion.equals("17")) {
            switch (opcion) {
                case "1" -> caja.agregarArticulo();
                case "2" -> caja.eliminarArticuloInventario();
                case "3" -> caja.listarInventario();
                case "4" -> caja.buscarArticulo();
                case "5" -> caja.listarHistorial();
                case "6" -> nomina.agregarEmpleado();
                case "7" -> nomina.eliminarEmpleado();
                case "8" -> nomina.listarEmpleados();
                case "9" -> nomina.buscarEmpleadoID();
                case "10" -> nomina.pagarNominaEmpleadoID();
                case "11" -> nomina.pagarNominaTotal();
                case "12" -> venta.agregarArticuloID(caja);
                case "13" -> venta.eliminarArticuloID();
                case "14" -> venta.listarArticulos();
                case "15" -> venta.mostrarArticulo();
                case "16" -> venta.vender(caja);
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
