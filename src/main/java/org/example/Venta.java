package org.example;

import java.util.ArrayList;
import java.util.List;

import static org.example.Utils.capturarID;

public class Venta {

    private List<Articulo> articulos;
    private double total;

    public List<Articulo> getArticulos() {
        return articulos;
    }

    public double getTotal() {
        return total;
    }

    public Venta(){
        this.articulos = new ArrayList<>();
        this.total = 0;
    }

    public void agregarArticuloID(Caja caja) {
        String id = capturarID();
        Articulo articulo = caja.getInventario().stream().filter(art -> art.getCodigo().equals(id)).findFirst().orElse(null);
        if (articulo != null) {
            this.articulos.add(articulo);
            this.total += articulo.getPrecio();
        }else{
            System.out.println("El articulo no se encuentra en el inventario");
        }
    }

    public void eliminarArticuloID() {
        Articulo articulo = buscarArticulo();
        long cantidad = this.articulos.stream().filter(art -> art.equals(articulo)).count();
        if (cantidad > 0) {
            this.articulos.remove(articulo);
            this.total -= articulo.getPrecio();
        } else {
            System.out.println("El articulo no se encuentra en el carrito");
        }
    }

    public void listarArticulos() {
        System.out.println("Lista de articulos:");
        this.articulos.forEach(System.out::println);
    }

    public Articulo buscarArticulo() {
        String id = capturarID();
        return articulos.stream().filter(art -> art.getCodigo().equals(id)).findFirst().orElseThrow();
    }
    public void mostrarArticulo() {
        System.out.println(buscarArticulo());
    }

    public void vender(Caja caja) {
        if (this.articulos.size() > 0) {

            System.out.println("----------------------------------");
            this.articulos.forEach(System.out::println);
            System.out.println(this.total);
            System.out.println("----------------------------------");
            caja.eliminarArticulosVenta(this.articulos);
            caja.setFondo(caja.getFondo() + this.total);
            System.out.println("Valor de venta" + this.total);
            this.articulos.clear();
            this.total = 0;
            System.out.println("Venta realizada con exito");
        } else {
            System.out.println("No hay articulos seleccionados para la venta");
        }
    }

}
