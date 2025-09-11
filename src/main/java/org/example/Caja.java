package org.example;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class Caja {

    private List<Venta> historial;
    private double fondo;

    public Caja() {
        this.historial = new ArrayList<>();
        this.fondo = 0;
    }

    public Caja(double fondo) {
        this.historial = new ArrayList<>();
        this.fondo = 0;
    }

    public List<Venta> getHistorial() {
        return historial;
    }

    public double getFondo() {
        return fondo;
    }


    public void agregarVenta(Caja venta) {
        this.historial.addAll(venta.getHistorial());
        this.fondo += venta.getFondo();
    }

    public void realizarVenta(Venta venta) {
        venta.setFecha(new Date().toString());
        this.historial.add(venta);
        this.fondo += venta.getTotal();
    }

    public void consultarEnHistorial(String fecha) {
        historial.stream().filter(venta -> fecha.equals(venta.getFecha())).forEach(System.out::println);
    }
    public void listarHistorial(){
        this.historial.forEach(System.out::println);
    }

}
