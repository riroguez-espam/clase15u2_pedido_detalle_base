import java.util.Locale;

public class DetallePedido {
    private Producto producto;
    private int cantidad;

    public DetallePedido(Producto producto, int cantidad) {
        this.producto = producto;
        this.cantidad = cantidad;
    }

    public double calcularSubtotal() {
        return producto.getPrecio() * cantidad;
    }

    public String obtenerLinea() {
        return producto.getNombre() + " x" + cantidad + " = $" + String.format(Locale.US, "%.2f", calcularSubtotal());
    }
}
