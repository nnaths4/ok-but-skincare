package modelo;

public class Producto {
    private int idProducto;
    private String nombre;
    private String descripcion;
    private double precioCompra;
    private double precioVenta;

    // Constructor vacío: por si se debe crear un producto vacio
    public Producto() {}

    // Constructor con parámetros: para insertar nuevos productos
    public Producto(int idProducto, String nombre, String descripcion, double precioCompra, double precioVenta) {
        this.idProducto = idProducto;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.precioCompra = precioCompra;
        this.precioVenta = precioVenta;
    }

    // Getters y Setters: getters son para leer datos, setters son para modificarlos
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public double getPrecioCompra() {
        return precioCompra;
    }

    public void setPrecioCompra(double precioCompra) {
        this.precioCompra = precioCompra;
    }

    public double getPrecioVenta() {
        return precioVenta;
    }

    public void setPrecioVenta(double precioVenta) {
        this.precioVenta = precioVenta;
    }
}
