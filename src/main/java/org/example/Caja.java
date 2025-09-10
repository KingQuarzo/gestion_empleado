package org.example;

import java.util.ArrayList;
import java.util.List;

public class Caja {
    private List<Articulo> historial;
    private double fondo;

    public Caja() {
        this.historial = new ArrayList<>();
        this.fondo = 0;
    }

    public Caja(double fondo) {
        this.historial = new ArrayList<>();
        this.fondo = 0;
    }

    public List<Articulo> getHistorial() {
        return historial;
    }

    public double getFondo() {
        return fondo;
    }

    public void agregarVenta(Caja venta) {
        this.historial.addAll(venta.getHistorial());
        this.fondo += venta.getFondo();
    }
}
