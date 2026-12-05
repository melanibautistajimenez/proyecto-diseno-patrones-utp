
package com.pedidos.decorator;
import com.pedidos.model.PedidoComponente;
public class DescuentoPorcentajeDecorator extends PedidoDecorator {
    private final double porcentaje; // Ej. 0.10 para 10%

    public DescuentoPorcentajeDecorator(PedidoComponente pedidoEnvuelto, double porcentaje) {
        super(pedidoEnvuelto);
        this.porcentaje = porcentaje;
    }

    @Override
    public double calcularTotal() {
        double totalAnterior = super.calcularTotal();
        return totalAnterior - (totalAnterior * porcentaje);
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + String.format(" + Descuento (%.0f%%)", porcentaje * 100);
    }
}
