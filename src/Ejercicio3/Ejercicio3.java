 
package Ejercicio3;
 
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Ejercicio3 {
     public static void main(String[] args) {
        ejercicio3();
    }

    static void ejercicio3() {

        Puesto puestoJefe = new Puesto(1, "Gerente de Ventas", 5000.00);
        Puesto puestoVendedor = new Puesto(2, "Vendedor", 2500.00);

        Personal jefe = new Personal(1, "Garcia", "Luis", "12345678", LocalDate.of(1980, 3, 15), puestoJefe, null);
        Personal vendedor1 = new Personal(2, "Lopez", "Maria", "87654321", LocalDate.of(1995, 7, 20), puestoVendedor, jefe);
        Personal vendedor2 = new Personal(3, "Torres", "Carlos", "11223344", LocalDate.of(1998, 1, 5), puestoVendedor, jefe);

        Natural clienteNatural = new Natural(1, "Av. Lima 123", "987654321", "juan@email.com",
                "Perez", "Juan", LocalDate.of(1990, 4, 10), "45678901", "M");

        Juridico clienteJuridico = new Juridico(2, "Jr. Cusco 456", "012345678", "empresa@email.com",
                "20123456789", "Empresa SAC", "01-5551234", "Ana Flores");

        Categoria cat1 = new Categoria(1, "Electronicos");
        Categoria cat2 = new Categoria(2, "Ropa");
        
        Producto prod1 = new Producto(1, 350.00, "Activo", cat1);
        Producto prod2 = new Producto(2, 120.00, "Activo", cat1);
        Producto prod3 = new Producto(3, 85.50, "Activo", cat2);

        Pedido pedido1 = new Pedido(1, LocalDate.of(2026, 5, 21), true, clienteNatural, vendedor1);
        Pedido pedido2 = new Pedido(2, LocalDate.of(2026, 5, 21), true, clienteJuridico, vendedor2);

        PedidoDetalle det1 = new PedidoDetalle(350.00, 1, pedido1, prod1);
        PedidoDetalle det2 = new PedidoDetalle(240.00, 2, pedido1, prod2);
        PedidoDetalle det3 = new PedidoDetalle(171.00, 2, pedido2, prod3);

        List<PedidoDetalle> lista = new ArrayList<>();
        lista.add(det1);
        lista.add(det2);
        lista.add(det3);

        System.out.println("=== DETALLES DE PEDIDOS ===");
        for (int i = 0; i < lista.size(); i++) {
            System.out.println(lista.get(i).toString());
        }

        System.out.println("\n=== DETALLES DEL PEDIDO 1 ===");
        for (int i = 0; i < lista.size(); i++) {
            if (lista.get(i).getPedido().getIdPedido() == 1) {
                System.out.println(lista.get(i).toString());
            }
        }

        System.out.println("\n=== PERSONAL A CARGO DE: " + jefe.getNombre() + " ===");
        List<Personal> personalList = new ArrayList<>();
        personalList.add(vendedor1);
        personalList.add(vendedor2);
        for (int i = 0; i < personalList.size(); i++) {
            if (personalList.get(i).getJefe() != null &&
                personalList.get(i).getJefe().getIdPersonal() == jefe.getIdPersonal()) {
                System.out.println(personalList.get(i).toString());
            }
        }
    }
}


