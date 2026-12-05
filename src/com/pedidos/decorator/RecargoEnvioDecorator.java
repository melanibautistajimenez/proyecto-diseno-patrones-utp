
package com.pedidos.decorator;
import com.pedidos.model.PedidoComponente;
public class RecargoEnvioDecorator extends PedidoDecorator {
    private final double costoEnvio;

    public RecargoEnvioDecorator(PedidoComponente pedidoEnvuelto, double costoEnvio) {
        super(pedidoEnvuelto);
        this.costoEnvio = costoEnvio;
    }

    @Override
    public double calcularTotal() {
        return super.calcularTotal() + costoEnvio;
    }

    @Override
    public String obtenerDescripcion() {
        return super.obtenerDescripcion() + String.format(" + Envio (S/ %.2f)", costoEnvio);
    }
}
