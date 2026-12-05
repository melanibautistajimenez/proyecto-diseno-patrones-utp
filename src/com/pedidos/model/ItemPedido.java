
package com.pedidos.model;

/**
 *
 * @author Melani
 */
public class ItemPedido {
    private final String producto;
    private final int cantidad;
    private final double precioUnitario;

    public ItemPedido(String producto, int cantidad, double precioUnitario) {
        this.producto = producto;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario;
    }

    // GRASP Experto: ItemPedido conoce su cantidad y precio, por lo tanto calcula su subtotal
    public double calcularSubtotal() {
        return cantidad * precioUnitario;
    }

    public String getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double getPrecioUnitario() { return precioUnitario; }

    @Override
    public String toString() {
        return String.format("%s (x%d) - S/ %.2f", producto, cantidad, calcularSubtotal());
    }
    
}
