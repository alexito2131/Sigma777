
package Ejercicio3;

public class Producto {
    private int idProducto;
    private Double precio;
    private String estado;
    private Categoria categoria;

    public Producto(int par, String producto_A, double par1) {
    }

    public Producto(int idProducto, Double precio, String estado, Categoria categoria) {
        this.idProducto = idProducto;
        this.precio = precio;
        this.estado = estado;
        this.categoria = categoria;
    }

    public int getIdProducto() {
        return idProducto;
    }

    public void setIdProducto(int idProducto) {
        this.idProducto = idProducto;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "Producto{" + "idProducto=" + idProducto + ", precio=" + precio + ", estado=" + estado + ", categoria=" + categoria + '}';
    }
}
