
package com.mycompany.confyware.usuario;

public class Administrador extends Usuario {

    public Administrador(int id, String nombre, String correo) {
        super(id, nombre, correo, "Administrador");
    }

    public void generarReporte() {
        System.out.println("El administrador está generando un reporte...");
    }
}
