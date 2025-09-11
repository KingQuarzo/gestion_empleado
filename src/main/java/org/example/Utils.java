package org.example;

import java.util.Scanner;

public class Utils {
    protected static String capturarID(){
        System.out.println("Ingrese el codigo de identificacion: ");
        Scanner scanner = new Scanner(System.in);
        return scanner.nextLine();
    }
}
