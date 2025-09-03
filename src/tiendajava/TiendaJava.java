/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiendajava;

//aquí se prueban los metodos de insertar, consultar, actualizar y borrar
import dao.*;
import modelo.*;
import java.util.List;

public class TiendaJava {
    public static void main(String[] args) {
        // ====== Listar Productos ======
        ProductoDAO productoDAO = new ProductoDAO();
        List<Producto> productos = productoDAO.listarProductos();
        System.out.println("=== LISTA DE PRODUCTOS ===");
        for (Producto p : productos) {
            System.out.println(p.getIdProducto() + " - " + p.getNombre() + " - " + p.getPrecioCompra());
        }

        // ====== Listar Clientes ======
        ClienteDAO clienteDAO = new ClienteDAO();
        List<Cliente> clientes = clienteDAO.listarClientes();
        System.out.println("\n=== LISTA DE CLIENTES ===");
        for (Cliente c : clientes) {
            System.out.println(c.getIdCliente() + " - " + c.getNombre() + " " + c.getPrimerApellido());
        }

        // ====== Listar Categorías ======
        CategoriaDAO categoriaDAO = new CategoriaDAO();
        List<Categoria> categorias = categoriaDAO.listarCategorias();
        System.out.println("\n=== LISTA DE CATEGORÍAS ===");
        for (Categoria cat : categorias) {
            System.out.println(cat.getIdCategoria() + " - " + cat.getNombre() + " - " + cat.getDescripcion());
        }

        // ====== Listar Métodos de Pago ======
        MetodoPagoDAO metodoPagoDAO = new MetodoPagoDAO();
        List<MetodoPago> metodos = metodoPagoDAO.listarMetodosPago();
        System.out.println("\n=== LISTA DE MÉTODOS DE PAGO ===");
        for (MetodoPago m : metodos) {
            System.out.println(m.getIdMetodoPago() + " - " + m.getDescripcion());
        }

        // ====== Listar Pedidos ======
        PedidoDAO pedidoDAO = new PedidoDAO();
        List<Pedido> pedidos = pedidoDAO.listarPedidos();
        System.out.println("\n=== LISTA DE PEDIDOS ===");
        for (Pedido ped : pedidos) {
            System.out.println("ID Pedido: " + ped.getIdPedido() + 
                               " | Fecha: " + ped.getFecha() + 
                               " | Cliente: " + (ped.getCliente() != null ? ped.getCliente().getNombre() : "null") + 
                               " | Método Pago: " + (ped.getMetodoPago() != null ? ped.getMetodoPago().getDescripcion() : "null"));
        }

        // ====== Listar Detalles de Pedido ======
        DetallePedidoDAO detalleDAO = new DetallePedidoDAO();
        List<DetallePedido> detalles = detalleDAO.listarDetalles();
        System.out.println("\n=== LISTA DE DETALLES DE PEDIDOS ===");
        for (DetallePedido d : detalles) {
            System.out.println("Pedido " + d.getIdPedido() + 
                               " | Producto " + d.getIdProducto() + 
                               " | Cantidad: " + d.getCantidad() + 
                               " | Precio Unitario: " + d.getPrecioUnitario());
        }

        // ====== Listar Producto-Categoría ======
        ProductoCategoriaDAO prodCatDAO = new ProductoCategoriaDAO();
        List<ProductoCategoria> relaciones = prodCatDAO.listarRelaciones();
        System.out.println("\n=== LISTA DE PRODUCTO-CATEGORÍA ===");
        for (ProductoCategoria pc : relaciones) {
            System.out.println("Producto " + pc.getIdProducto() + " está en Categoría " + pc.getIdCategoria());
        }
    }
}