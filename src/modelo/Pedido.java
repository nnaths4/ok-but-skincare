package modelo;

import java.util.Date;

public class Pedido {
    private int idPedido;
    private Date fecha;
    private Cliente cliente;
    private MetodoPago metodoPago;

    // Constructor vacío
    public Pedido() {}

    // Constructor con parámetros
    public Pedido(int idPedido, Date fecha, Cliente cliente, MetodoPago metodoPago) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.cliente = cliente;
        this.metodoPago = metodoPago;
    }

    // Getters y setters
    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public MetodoPago getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(MetodoPago metodoPago) {
        this.metodoPago = metodoPago;
    }
}
