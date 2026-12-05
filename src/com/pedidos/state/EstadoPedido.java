
package com.pedidos.state;
import com.pedidos.model.Pedido;
public interface EstadoPedido {
    String getNombre();
    void pagar(Pedido pedido);
    void enviar(Pedido pedido);
    void cancelar(Pedido pedido);
    
}
