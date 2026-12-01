public class Main {
    public static void main(String[] args) {
        Producto laptop = new Producto("P-01", "Laptop 14 pulgadas", 750.00);
        Producto mouse = new Producto("P-02", "Mouse Inalambrico", 25.50);

        Pedido pedido = new Pedido("PED-2026-01", "Cliente 1");
        pedido.agregarDetalle(laptop, 1);
        pedido.agregarDetalle(mouse, 2);
        pedido.mostrarResumen();

        Producto mochila = new Producto("P-03", "Mochila Ejecutiva", 45.00);
        pedido.agregarDetalle(mochila, 1);
        pedido.mostrarResumen();

        pedido.cancelarPedido();
        System.out.println("Producto intacto en catalogo tras cancelar pedido: " + laptop.getNombre() + " ($" + laptop.getPrecio() + ")");
        System.out.println("Producto intacto en catalogo tras cancelar pedido: " + mouse.getNombre() + " ($" + mouse.getPrecio() + ")");
    }
}
