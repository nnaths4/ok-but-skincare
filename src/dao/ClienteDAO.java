package dao;

import modelo.Cliente;
import conexion.ConexionBD;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ClienteDAO {

    // Crear un cliente
    public void insertarCliente(Cliente cliente) {
        String sql = "INSERT INTO cliente (nombre, primer_apellido, segundo_apellido, email, telefono, direccion, ciudad, departamento) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getPrimerApellido());
            ps.setString(3, cliente.getSegundoApellido());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getDireccion());
            ps.setString(7, cliente.getCiudad());
            ps.setString(8, cliente.getDepartamento());

            ps.executeUpdate();
            System.out.println("Cliente insertado correctamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error al insertar cliente: " + e.getMessage());
        }
    }

    // Leer todos los clientes
    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM cliente";
        try (Connection con = ConexionBD.conectar();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Cliente c = new Cliente(
                    rs.getInt("id_cliente"),
                    rs.getString("nombre"),
                    rs.getString("primer_apellido"),
                    rs.getString("segundo_apellido"),
                    rs.getString("email"),
                    rs.getString("telefono"),
                    rs.getString("direccion"),
                    rs.getString("ciudad"),
                    rs.getString("departamento")
                );
                lista.add(c);
            }
        } catch (Exception e) {
            System.out.println("Ocurrió un error al listar clientes: " + e.getMessage());
        }
        return lista;
    }

    // Actualizar cliente
    public void actualizarCliente(Cliente cliente) {
        String sql = "UPDATE cliente SET nombre=?, primer_apellido=?, segundo_apellido=?, email=?, telefono=?, direccion=?, ciudad=?, departamento=? "
                   + "WHERE id_cliente=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getPrimerApellido());
            ps.setString(3, cliente.getSegundoApellido());
            ps.setString(4, cliente.getEmail());
            ps.setString(5, cliente.getTelefono());
            ps.setString(6, cliente.getDireccion());
            ps.setString(7, cliente.getCiudad());
            ps.setString(8, cliente.getDepartamento());
            ps.setInt(9, cliente.getIdCliente());

            ps.executeUpdate();
            System.out.println("Cliente actualizado correctamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error al actualizar cliente: " + e.getMessage());
        }
    }

    // Eliminar cliente
    public void eliminarCliente(int idCliente) {
        String sql = "DELETE FROM cliente WHERE id_cliente=?";
        try (Connection con = ConexionBD.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.executeUpdate();
            System.out.println("Cliente eliminado correctamente.");
        } catch (Exception e) {
            System.out.println("Ocurrió un error al eliminar cliente: " + e.getMessage());
        }
    }
}
