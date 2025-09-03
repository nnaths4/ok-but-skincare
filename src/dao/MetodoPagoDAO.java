package dao;

import conexion.ConexionBD;
import modelo.MetodoPago;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetodoPagoDAO {

    // INSERTAR
    public boolean insertarMetodoPago(MetodoPago metodo) {
        String sql = "INSERT INTO metodo_pago (descripcion) VALUES (?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, metodo.getDescripcion());
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Ocurrió un error al insertar método de pago: " + e.getMessage());
            return false;
        }
    }

    // LISTAR
    public List<MetodoPago> listarMetodosPago() {
        List<MetodoPago> lista = new ArrayList<>();
        String sql = "SELECT * FROM metodo_pago";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                MetodoPago m = new MetodoPago(
                    rs.getInt("id_metodo_pago"),
                    rs.getString("descripcion")
                );
                lista.add(m);
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error al listar métodos de pago: " + e.getMessage());
        }
        return lista;
    }

    // ACTUALIZAR
    public boolean actualizarMetodoPago(MetodoPago metodo) {
        String sql = "UPDATE metodo_pago SET descripcion=? WHERE id_metodo_pago=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, metodo.getDescripcion());
            ps.setInt(2, metodo.getIdMetodoPago());
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Ocurrió un error al actualizar método de pago: " + e.getMessage());
            return false;
        }
    }

    // ELIMINAR
    public boolean eliminarMetodoPago(int idMetodoPago) {
        String sql = "DELETE FROM metodo_pago WHERE id_metodo_pago=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, idMetodoPago);
            ps.executeUpdate();
            return true;

        } catch (Exception e) {
            System.out.println("Ocurrió un error al eliminar método de pago: " + e.getMessage());
            return false;
        }
    }
}
