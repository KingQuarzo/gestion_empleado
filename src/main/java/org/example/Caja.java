package org.example;

import java.util.ArrayList;
import java.util.List;

public class Caja {
    private List<Venta> ventas;
    private double fondo;

    public Caja() {
        this.ventas = new ArrayList<>();
        this.fondo = 0;
    }

    public List<Venta> getVentas() {
        return ventas;
    }

    public void setVentas(List<Venta> ventas) {
        this.ventas = ventas;
    }

    public double getFondo() {
        return fondo;
    }

    public void setFondo(double fondo) {
        this.fondo = fondo;
    }
}
