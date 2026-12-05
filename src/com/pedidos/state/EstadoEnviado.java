
package com.pedidos.state;
import com.pedidos.model.Pedido;
public class EstadoEnviado implements EstadoPedido {
    @Override
    public String getNombre() { return "ENVIADO"; }

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue pagado y enviado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("El pedido ya fue enviado anteriormente.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new IllegalStateException("No se puede cancelar un pedido que ya fue ENVIADO.");
    }
    
}
