package org.example;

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

    @Override
    public String toString() {
        return nombre + " (" + rol + ") - Salario: $" + salario;
    }
}
