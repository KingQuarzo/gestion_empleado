package org.example;

import java.util.List;

public class Venta {

    private List<Articulo> articulos;
    private String fecha;
    private double total;

    public List<Articulo> getArticulos() {
        return articulos;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public double getTotal() {
        return total;
    }

    public void agregarArticulo(Articulo articulo){
        this.articulos.add(articulo);
        this.total += articulo.getPrecio();
    }

}
