import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Pedido {
    private String codigo;
    private String cliente;
    private List<DetallePedido> detalles;

    public Pedido(String codigo, String cliente) {
        this.codigo = codigo;
        this.cliente = cliente;
        this.detalles = new ArrayList<>();
    }

    public void agregarDetalle(Producto producto, int cantidad) {
        if (producto != null && cantidad > 0) {
            detalles.add(new DetallePedido(producto, cantidad));
        }
    }

    public double calcularTotal() {
        double total = 0.0;
        for (DetallePedido d : detalles) {
            total += d.calcularSubtotal();
        }
        return total;
    }

    public void cancelarPedido() {
        detalles.clear();
        System.out.println("Pedido " + codigo + " cancelado: sus detalles fueron eliminados (items = " + detalles.size() + ").");
    }

    public void mostrarResumen() {
        System.out.println("Pedido " + codigo + " | Cliente: " + cliente + " | Items: " + detalles.size());
        for (DetallePedido d : detalles) {
            System.out.println(" - " + d.obtenerLinea());
        }
        System.out.println("Total a pagar: $" + String.format(Locale.US, "%.2f", calcularTotal()));
    }
}
