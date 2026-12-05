
package com.pedidos.decorator;
import com.pedidos.model.PedidoComponente;
public class PedidoDecorator implements PedidoComponente {
    protected final PedidoComponente pedidoEnvuelto;

    public PedidoDecorator(PedidoComponente pedidoEnvuelto) {
        this.pedidoEnvuelto = pedidoEnvuelto;
    }

    @Override
    public double calcularTotal() {
        return pedidoEnvuelto.calcularTotal();
    }

    @Override
    public String obtenerDescripcion() {
        return pedidoEnvuelto.obtenerDescripcion();
    }
    
}
