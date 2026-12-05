package com.pedidos.state;
import com.pedidos.model.Pedido;
public class EstadoPendiente implements EstadoPedido {
    @Override
    public String getNombre() { return "PENDIENTE"; }

    @Override
    public void pagar(Pedido pedido) {
        System.out.println("-> Pedido #" + pedido.getId() + " marcado como PAGADO.");
        pedido.setEstado(new EstadoPagado());
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new IllegalStateException("No se puede enviar un pedido PENDIENTE. Debe pagarse primero.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        System.out.println("-> Pedido #" + pedido.getId() + " CANCELADO desde estado Pendiente.");
        pedido.setEstado(new EstadoCancelado());
    }
    
}
