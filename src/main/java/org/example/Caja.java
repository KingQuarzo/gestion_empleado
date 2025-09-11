package org.example;

import java.util.ArrayList;
import java.util.List;

import static org.example.Articulo.crearArticulo;
import static org.example.Utils.capturarID;

public class Caja {

    private List<Venta> historial;
    private List<Articulo> inventario;
    private double fondo;

    public List<Venta> getHistorial() {
        return historial;
    }

    public double getFondo() {
        return fondo;
    }

    public List<Articulo> getInventario() {
        return inventario;
    }

    public void setInventario(List<Articulo> inventario) {
        this.inventario = inventario;
    }

    public Caja() {
        this.historial = new ArrayList<>();
        this.inventario = new ArrayList<>();
        this.fondo = 100000;
    }

    public void setFondo(double fondo) {
        this.fondo = fondo;
    }

    public void listarHistorial() {
        if(!this.historial.isEmpty()) {
            this.historial.forEach(System.out::println);
        }else {
            System.out.println("No hay ventas en el historial");
        }
    }

    public void listarInventario() {
        if(!this.inventario.isEmpty()) {
            this.inventario.forEach(System.out::println);
        }else {
            System.out.println("No hay articulos en el inventario");
        }
    }

    public void agregarArticulo(){
        Articulo articulo = crearArticulo();
        this.inventario.add(articulo);
        System.out.println("Se agrego el articulo: " + articulo);
    }

    public void buscarArticulo(){
        String id = capturarID();
        System.out.println(this.inventario.stream().filter(art ->
                art.getCodigo().equals(id)).findFirst().orElseThrow());
    }

    public void eliminarArticulosVenta(List<Articulo> articulosVenta){
        this.inventario.removeAll(articulosVenta);
    }

    public void eliminarArticuloInventario(){
        String id = capturarID();
        this.inventario.removeIf(art -> art.getCodigo().equals(id));
    }

}
