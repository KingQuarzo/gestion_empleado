package org.example;

import java.util.ArrayList;
import java.util.List;

import static org.example.Empleado.crearEmpleado;
import static org.example.Utils.capturarID;

public class Nomina {
    private List<Empleado> empleados;
    private Caja caja;

    public Nomina(Caja caja) {
        this.empleados = new ArrayList<>();
        this.caja = caja;
    }

    public void agregarEmpleado() {
        Empleado empleado = crearEmpleado();
        this.empleados.add(empleado);
        System.out.println("Empleado agregado: " + empleado);
    }

    public void eliminarEmpleado() {
        String id = capturarID();
        empleados.removeIf(emp -> emp.getId().equals(id));
        System.out.println("Empleado eliminado con ID: " + id);
    }

    private Empleado buscarEmpleado(String id) {
        return empleados.stream().filter(emp -> emp.getId().equals(id)).findFirst().orElse(null);
    }

    public void buscarEmpleadoID() {
        if (!this.empleados.isEmpty()) {
            buscarEmpleado(capturarID());
        } else {
            System.out.println("No hay empleados con ese ID");
        }
    }

    public void pagarNominaTotal() {
        boolean fondoDisponible = true;
        if(!empleados.isEmpty()) {
            int i = 0;
            while (fondoDisponible && i < empleados.size()) {
                fondoDisponible = pagarNominaEmpleado(this.empleados.get(i).getId());
                i++;
            }
        }else {
            System.out.println("No hay empleados");
        }
    }

    public boolean pagarNominaEmpleado(String id) {
        Empleado emp = buscarEmpleado(id);
        if (emp != null) {
            if (this.caja.getFondo() >= emp.getSalario()) {
                this.caja.setFondo(this.caja.getFondo() - emp.getSalario());
                System.out.println("- " + emp.getNombre() + " recibió $" + emp.getSalario());
                return true;
            } else {
                System.out.println("No se tienen suficientes fondos");
                return false;
            }
        }
        System.out.println("El empleado no existe");
        return false;

    }

    public void pagarNominaEmpleadoID() {
        pagarNominaEmpleado(capturarID());
    }

    public void listarEmpleados() {
        System.out.println("Lista de empleados:");
        this.empleados.forEach(System.out::println);
    }

}
