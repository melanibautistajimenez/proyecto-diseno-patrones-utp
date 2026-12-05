
package com.pedidos.model;
import com.pedidos.state.EstadoPedido;
import com.pedidos.state.EstadoPendiente;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Pedido implements PedidoComponente {
    private final String id;
    private final String cliente;
    private final List<ItemPedido> items;
    private EstadoPedido estado;

    public Pedido(String id, String cliente) {
        this.id = id;
        this.cliente = cliente;
        this.items = new ArrayList<>();
        this.estado = new EstadoPendiente(); // Estado inicial
    }

    public void agregarItem(ItemPedido item) {
        if (!(estado instanceof EstadoPendiente)) {
            throw new IllegalStateException("Solo se pueden agregar items cuando el pedido está PENDIENTE.");
        }
        items.add(item);
    }

    // GRASP Experto: Pedido contiene la lista de ítems y calcula el total base
    @Override
    public double calcularTotal() {
        return items.stream().mapToDouble(ItemPedido::calcularSubtotal).sum();
    }

    @Override
    public String obtenerDescripcion() {
        return String.format("Pedido #%s [Cliente: %s | Estado: %s]", id, cliente, estado.getNombre());
    }

    // Delegación al patrón State
    public void pagar() {
        estado.pagar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }
    

    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }

    public EstadoPedido getEstado() { return estado; }
    public String getId() { return id; }
    public String getCliente() { return cliente; }
    public List<ItemPedido> getItems() { return Collections.unmodifiableList(items); }

    
}
