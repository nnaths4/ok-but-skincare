package modelo;

public class ProductoCategoria {
    private int idProducto;
    private int idCategoria;

    // Constructor vacío
    public ProductoCategoria() {}

    // Constructor con parámetros
    public ProductoCategoria(int idProducto, int idCategoria) {
        this.idProducto = idProducto;
        this.idCategoria = idCategoria;
    }

    // Getters y Setters
    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }
}
