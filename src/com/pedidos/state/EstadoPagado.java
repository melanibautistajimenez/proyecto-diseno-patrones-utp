
package com.pedidos.state;

import com.pedidos.model.Pedido;
public class EstadoPagado implements EstadoPedido {
    @Override
    public String getNombre() { return "PAGADO"; }

    @Override
    public void pagar(Pedido pedido) {
        throw new IllegalStateException("El pedido #" + pedido.getId() + " ya se encuentra PAGADO.");
    }

    @Override
    public void enviar(Pedido pedido) {
        System.out.println("-> Pedido #" + pedido.getId() + " ENVIADO al cliente.");
        pedido.setEstado(new EstadoEnviado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> Pedido #" + pedido.getId() + " CANCELADO (se iniciara reembolso).");
        pedido.setEstado(new EstadoCancelado());
    }
    
}
