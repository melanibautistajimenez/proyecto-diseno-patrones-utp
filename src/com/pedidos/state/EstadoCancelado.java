
package com.pedidos.state;
import com.pedidos.model.Pedido;
public class EstadoCancelado implements EstadoPedido {
    @Override
    public String getNombre() { return "CANCELADO"; }

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("No se puede pagar un pedido CANCELADO.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("No se puede enviar un pedido CANCELADO.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya se encuentra CANCELADO.");
    }
    
}
