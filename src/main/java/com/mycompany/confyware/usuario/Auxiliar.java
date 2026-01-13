
package com.mycompany.confyware.usuario;

public class Auxiliar extends Usuario {

    public Auxiliar(int id, String nombre, String correo) {
        super(id, nombre, correo, "Auxiliar");
    }

    public void registrarVenta() {
        System.out.println("El auxiliar está registrando una venta...");
    }
}
