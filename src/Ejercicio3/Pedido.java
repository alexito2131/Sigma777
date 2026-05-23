
package Ejercicio3;

import java.time.LocalDate;

public class Pedido {
    private int idPedido;
    private LocalDate fecha;
    private Boolean estado;
    private Cliente cliente;
    private Personal personal;

    public Pedido() {
    }

    public Pedido(int idPedido, LocalDate fecha, Boolean estado, Cliente cliente, Personal personal) {
        this.idPedido = idPedido;
        this.fecha = fecha;
        this.estado = estado;
        this.cliente = cliente;
        this.personal = personal;
    }

    public int getIdPedido() {
        return idPedido;
    }

    public void setIdPedido(int idPedido) {
        this.idPedido = idPedido;
    }

    public LocalDate getFecha() {
        return fecha;
    }

    public void setFecha(LocalDate fecha) {
        this.fecha = fecha;
    }

    public Boolean getEstado() {
        return estado;
    }

    public void setEstado(Boolean estado) {
        this.estado = estado;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    public Personal getPersonal() {
        return personal;
    }

    public void setPersonal(Personal personal) {
        this.personal = personal;
    }

    @Override
    public String toString() {
        return "Pedido{" + "idPedido=" + idPedido + ", fecha=" + fecha + ", estado=" + estado + ", cliente=" + cliente + ", personal=" + personal + '}';
    }
    
}
