
package Ejercicio3;

public class PedidoDetalle {
    private Double importe;
    private Integer cantidad;
    private Pedido pedido;
    private Producto producto;

    public PedidoDetalle(Double importe, Integer cantidad, Pedido pedido, Producto producto) {
        this.importe = importe;
        this.cantidad = cantidad;
        this.pedido = pedido;
        this.producto = producto;
    }

    public Double getImporte() {
        return importe;
    }

    public void setImporte(Double importe) {
        this.importe = importe;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(Pedido pedido) {
        this.pedido = pedido;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }

    @Override
    public String toString() {
        return "PedidoDetalle{" + "importe=" + importe + ", cantidad=" + cantidad + ", pedido=" + pedido + ", producto=" + producto + '}';
    }
    
}
