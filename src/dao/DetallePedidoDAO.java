package dao;

import conexion.ConexionBD;
import modelo.DetallePedido;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DetallePedidoDAO {

    // 0. Crear un detalle de pedido
    public boolean insertarDetalle(DetallePedido detalle) {
        String sql = "INSERT INTO detalle_pedido (id_pedido, id_producto, cantidad, precio_unitario) VALUES (?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, detalle.getIdPedido());
            ps.setInt(2, detalle.getIdProducto());
            ps.setInt(3, detalle.getCantidad());
            ps.setDouble(4, detalle.getPrecioUnitario());

            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            System.out.println("Error insertando detalle: " + e.getMessage());
            return false;
        }
    }

    // 1. Listar todos los detalles
    public List<DetallePedido> listarDetalles() {
        List<DetallePedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM detalle_pedido";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                DetallePedido detalle = new DetallePedido(
                        rs.getInt("id_pedido"),
                        rs.getInt("id_producto"),
                        rs.getInt("cantidad"),
                        rs.getDouble("precio_unitario")
                );
                lista.add(detalle);
            }
        } catch (SQLException e) {
            System.out.println("Error listando detalles: " + e.getMessage());
        }
        return lista;
    }

    // 2. Obtener detalle por clave compuesta
    public DetallePedido obtenerDetalle(int idPedido, int idProducto) {
        String sql = "SELECT * FROM detalle_pedido WHERE id_pedido = ? AND id_producto = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            ps.setInt(2, idProducto);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new DetallePedido(
                            rs.getInt("id_pedido"),
                            rs.getInt("id_producto"),
                            rs.getInt("cantidad"),
                            rs.getDouble("precio_unitario")
                    );
                }
            }
        } catch (SQLException e) {
            System.out.println("Error obteniendo detalle: " + e.getMessage());
        }
        return null;
    }

    // 3. Actualizar detalle
    public boolean actualizarDetalle(DetallePedido detalle) {
        String sql = "UPDATE detalle_pedido SET cantidad = ?, precio_unitario = ? WHERE id_pedido = ? AND id_producto = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, detalle.getCantidad());
            ps.setDouble(2, detalle.getPrecioUnitario());
            ps.setInt(3, detalle.getIdPedido());
            ps.setInt(4, detalle.getIdProducto());

            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            System.out.println("Error actualizando detalle: " + e.getMessage());
            return false;
        }
    }

    // 4. Eliminar detalle
    public boolean eliminarDetalle(int idPedido, int idProducto) {
        String sql = "DELETE FROM detalle_pedido WHERE id_pedido = ? AND id_producto = ?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPedido);
            ps.setInt(2, idProducto);

            int filas = ps.executeUpdate();
            return filas > 0;
        } catch (SQLException e) {
            System.out.println("Error eliminando detalle: " + e.getMessage());
            return false;
        }
    }
}
