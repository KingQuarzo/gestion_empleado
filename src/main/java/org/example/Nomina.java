package org.example;

import java.util.ArrayList;
import java.util.List;

public class Nomina {
    private Empleado administrador;
    private List<Empleado> empleados;
    private Caja caja;

    public Nomina(Empleado administrador, Caja caja) {
        this.administrador = administrador;
        this.empleados = new ArrayList<>();
        this.caja = caja;
    }

    public void agregarEmpleado(Empleado empleado) {
        empleados.add(empleado);
        System.out.println("✅ Empleado agregado: " + empleado);
    }

    public void eliminarEmpleado(String id) {
        empleados.removeIf(emp -> emp.getId().equals(id));
        System.out.println("❌ Empleado eliminado con ID: " + id);
    }

    public Empleado buscarEmpleado(String id) {
        return empleados.stream().filter(emp -> emp.getId().equals(id)).findFirst().orElseThrow();
    }

    public void pagarNominaTotal() {
        empleados.forEach(emp -> pagarNominaEmpleado(emp.getId()));
    }

    public void pagarNominaEmpleado(String id) {
        Empleado emp = buscarEmpleado(id);
        System.out.println("- " + emp.getNombre() + " recibió $" + emp.getSalario());
    }

    public void listarEmpleados() {
        System.out.println("📋 Lista de empleados:");
        for (Empleado emp : empleados) {
            System.out.println(emp);
        }
    }
}
