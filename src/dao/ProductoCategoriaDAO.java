package dao;

import conexion.ConexionBD;
import modelo.ProductoCategoria;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductoCategoriaDAO {

    // 1. Insertar relación producto-categoría
    public boolean insertarRelacion(ProductoCategoria pc) {
        String sql = "INSERT INTO producto_categoria (id_producto, id_categoria) VALUES (?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, pc.getIdProducto());
            ps.setInt(2, pc.getIdCategoria());
            ps.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Error insertando relación: " + e.getMessage());
            return false;
        }
    }

    // 2. Listar todas las relaciones
    public List<ProductoCategoria> listarRelaciones() {
        List<ProductoCategoria> lista = new ArrayList<>();
        String sql = "SELECT * FROM producto_categoria";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                ProductoCategoria pc = new ProductoCategoria(
                        rs.getInt("id_producto"),
                        rs.getInt("id_categoria")
                );
                lista.add(pc);
            }
        } catch (SQLException e) {
            System.out.println("Error listando relaciones: " + e.getMessage());
        }
        return lista;
    }

    // no hay Update porque es una tabla que solo se define por la relación entre los ID de Producto y Categoría, sin mas atributos
    
    // 3. Eliminar una relación
    public boolean eliminarRelacion(int idProducto, int idCategoria) {
        String sql = "DELETE FROM producto_categoria WHERE id_producto = ? AND id_categoria = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idProducto);
            ps.setInt(2, idCategoria);

            int filas = ps.executeUpdate();
            return filas > 0;

        } catch (SQLException e) {
            System.out.println("Error eliminando relación: " + e.getMessage());
            return false;
        }
    }
}
