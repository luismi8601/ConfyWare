package com.mycompany.confyware.producto;

public class Producto {

    private int id;
    private String nombre;
    private Categoria categoria;
    private double precio;
    private int stock;

    public Producto(int id, String nombre, Categoria categoria, double precio, int stock) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
        this.stock = stock;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    public int getStock() {
        return stock;
    }

    public void reducirStock(int cantidad) {
        if (cantidad <= stock) {
            stock -= cantidad;
        } else {
            System.out.println("Stock insuficiente para el producto: " + nombre);
        }
    }

    public void mostrarProducto() {
        System.out.println("Producto ID: " + id);
        System.out.println("Nombre: " + nombre);
        System.out.println("Categoría: " + categoria.getNombre());
        System.out.println("Precio: $" + precio);
        System.out.println("Stock: " + stock);
        System.out.println("-------------------------");
    }
}
