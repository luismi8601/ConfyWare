package com.mycompany.confyware.ventas;

import java.time.LocalDate;

public class Venta {

    private int id;
    private String descripcion;
    private double total;
    private LocalDate fecha;

    public Venta(int id, String descripcion, double total) {
        this.id = id;
        this.descripcion = descripcion;
        this.total = total;
        this.fecha = LocalDate.now(); // fecha automática
    }

    public int getId() {
        return id;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public double getTotal() {
        return total;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void mostrarVenta() {
        System.out.println("Venta ID: " + id);
        System.out.println("Descripción: " + descripcion);
        System.out.println("Total: $" + total);
        System.out.println("Fecha: " + fecha);
        System.out.println("-------------------------");
    }
}
