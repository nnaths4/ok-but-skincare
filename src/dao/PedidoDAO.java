package dao;

import conexion.ConexionBD;
import modelo.Pedido;
import modelo.Cliente;
import modelo.MetodoPago;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PedidoDAO {

    // ✅ Crear un pedido nuevo
    public void insertarPedido(Pedido pedido) {
        String sql = "INSERT INTO pedido (fecha_pedido, id_cliente, id_metodo_pago) VALUES (?, ?, ?)";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(pedido.getFecha().getTime()));
            ps.setInt(2, pedido.getCliente().getIdCliente());
            ps.setInt(3, pedido.getMetodoPago().getIdMetodoPago());

            ps.executeUpdate();
            System.out.println(" Pedido insertado correctamente.");
        } catch (Exception e) {
            System.out.println(" Error al insertar pedido: " + e.getMessage());
        }
    }

    // ✅ Listar todos los pedidos
    public List<Pedido> listarPedidos() {
        List<Pedido> lista = new ArrayList<>();
        String sql = "SELECT * FROM pedido";

        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Pedido pedido = new Pedido();
                pedido.setIdPedido(rs.getInt("id_pedido"));

                // Relación con cliente
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("id_cliente"));
                pedido.setCliente(cliente);

                // Relación con método de pago
                MetodoPago metodo = new MetodoPago();
                metodo.setIdMetodoPago(rs.getInt("id_metodo_pago"));
                pedido.setMetodoPago(metodo);

                pedido.setFecha(rs.getDate("fecha_pedido"));

                lista.add(pedido);
            }
        } catch (Exception e) {
            System.out.println(" Error al listar pedidos: " + e.getMessage());
        }
        return lista;
    }

    // ✅ Buscar un pedido por ID
    public Pedido obtenerPedidoPorId(int id) {
        Pedido pedido = null;
        String sql = "SELECT * FROM pedido WHERE id_pedido = ?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                pedido = new Pedido();
                pedido.setIdPedido(rs.getInt("id_pedido"));

                // Relación con cliente
                Cliente cliente = new Cliente();
                cliente.setIdCliente(rs.getInt("id_cliente"));
                pedido.setCliente(cliente);

                // Relación con método de pago
                MetodoPago metodo = new MetodoPago();
                metodo.setIdMetodoPago(rs.getInt("id_metodo_pago"));
                pedido.setMetodoPago(metodo);

                pedido.setFecha(rs.getDate("fecha_pedido"));
            }
        } catch (Exception e) {
            System.out.println(" Error al obtener pedido: " + e.getMessage());
        }
        return pedido;
    }

    // ✅ Actualizar un pedido
    public void actualizarPedido(Pedido pedido) {
        String sql = "UPDATE pedido SET fecha_pedido=?, id_cliente=?, id_metodo_pago=? WHERE id_pedido=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDate(1, new java.sql.Date(pedido.getFecha().getTime()));
            ps.setInt(2, pedido.getCliente().getIdCliente());
            ps.setInt(3, pedido.getMetodoPago().getIdMetodoPago());
            ps.setInt(4, pedido.getIdPedido());

            ps.executeUpdate();
            System.out.println(" Pedido actualizado correctamente.");
        } catch (Exception e) {
            System.out.println(" Error al actualizar pedido: " + e.getMessage());
        }
    }

    // ✅ Eliminar un pedido por ID
    public void eliminarPedido(int id) {
        String sql = "DELETE FROM pedido WHERE id_pedido=?";

        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println(" Pedido eliminado correctamente.");
        } catch (Exception e) {
            System.out.println(" Error al eliminar pedido: " + e.getMessage());
        }
    }
}
