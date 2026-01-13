package com.mycompany.confyware.dao;

import com.mycompany.confyware.db.ConexionDB;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO {

    // INSERT(crear Categoria)
    public void insertarCategoria(String nombre, String descripcion) {

        String sql = "INSERT INTO categoria (nombre, descripcion) VALUES (?, ?)";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nombre);
            ps.setString(2, descripcion);

            ps.executeUpdate();
            System.out.println("Categoria insertada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al insertar categoria");
            e.printStackTrace();
        }
    }

    // SELECT (listar categorias)
    public List<String> listarCategorias() {

        List<String> categorias = new ArrayList<>();
        String sql = "SELECT nombre FROM categoria";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                categorias.add(rs.getString("nombre"));
            }

        } catch (SQLException e) {
            System.out.println("Error al listar categorias");
            e.printStackTrace();
        }

        return categorias;
    }

    // UPDATE(actualizar una categoria)
    public void actualizarCategoria(int id, String nuevoNombre, String nuevaDescripcion) {

        String sql = "UPDATE categoria SET nombre = ?, descripcion = ? WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, nuevoNombre);
            ps.setString(2, nuevaDescripcion);
            ps.setInt(3, id);

            ps.executeUpdate();
            System.out.println("Categoria actualizada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al actualizar categoria");
            e.printStackTrace();
        }
    }

    // DELETE(eliminar una categoria)
    public void eliminarCategoria(int id) {

        String sql = "DELETE FROM categoria WHERE id = ?";

        try (Connection conn = ConexionDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Categoria eliminada correctamente");

        } catch (SQLException e) {
            System.out.println("Error al eliminar categoria");
            e.printStackTrace();
        }
    }
}
