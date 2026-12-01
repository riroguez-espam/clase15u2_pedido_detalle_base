# Composición `Pedido` – `DetallePedido` y Agregación `Producto`

**Asignatura:** Programación Orientada a Objetos (`CDS-0201`) — Sesión 15 (30/11/2026)

## Objetivo
Implementar las relaciones de **Composición** (`Pedido` ◆── `DetallePedido`) y **Agregación** (`DetallePedido` ◇── `Producto`) completando los 5 bloques `TODO` del proyecto base, junto con su organizador gráfico comparativo y diagrama UML en Draw.io.

## Estructura del Proyecto

- `Producto.java`: Entidad independiente del catálogo (código, nombre, precio).
- `DetallePedido.java`: Parte dependiente de `Pedido` que referencia un `Producto`, calcula su subtotal (`calcularSubtotal()`) y formatea la línea del detalle (`obtenerLinea()`).
- `Pedido.java`: Contenedor que crea y gestiona internamente los `DetallePedido` (`agregarDetalle()`, `calcularTotal()`, `cancelarPedido()` y `mostrarResumen()`).
- `Main.java`: Flujo de prueba que agrega tres productos al pedido, muestra el resumen actualizado, cancela el pedido (`items = 0`) y verifica que los `Producto` siguen existiendo en el catálogo.
- `organizador_grafico_2_uml.drawio`: Organizador Gráfico 2 con cuadro comparativo visual (Asociación, Agregación y Composición) y diagrama UML completo con tipos y multiplicidades.

## Compilación y Ejecución

```bash
javac *.java
java Main
```

## Salida Esperada en Consola

```text
Pedido PED-2026-01 | Cliente: Cliente 1 | Items: 2
 - Laptop 14 pulgadas x1 = $750.00
 - Mouse Inalambrico x2 = $51.00
Total a pagar: $801.00
Pedido PED-2026-01 | Cliente: Cliente 1 | Items: 3
 - Laptop 14 pulgadas x1 = $750.00
 - Mouse Inalambrico x2 = $51.00
 - Mochila Ejecutiva x1 = $45.00
Total a pagar: $846.00
Pedido PED-2026-01 cancelado: sus detalles fueron eliminados (items = 0).
Producto intacto en catalogo tras cancelar pedido: Laptop 14 pulgadas ($750.0)
Producto intacto en catalogo tras cancelar pedido: Mouse Inalambrico ($25.5)
```
