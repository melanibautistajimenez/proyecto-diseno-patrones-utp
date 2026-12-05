package com.pedidos.controller;

import com.pedidos.decorator.DescuentoPorcentajeDecorator;
import com.pedidos.decorator.RecargoEnvioDecorator;
import com.pedidos.factory.PagoFactory;
import com.pedidos.factory.ProcesadorPago;
import com.pedidos.model.ItemPedido;
import com.pedidos.model.Pedido;
import com.pedidos.model.PedidoComponente;
import java.util.HashMap;
import java.util.Map;
import java.util.LinkedHashMap;

public class PedidoController {

    private final Map<String, Pedido> repositorioPedidos = new HashMap<>();

    public Pedido crearPedido(String id, String cliente) {
        Pedido pedido = new Pedido(id, cliente);
        repositorioPedidos.put(id, pedido);
        return pedido;
    }

    public void agregarProducto(String idPedido, String producto, int cantidad, double precio) {
        Pedido pedido = buscarPedido(idPedido);
        pedido.agregarItem(new ItemPedido(producto, cantidad, precio));
    }

    public PedidoComponente calcularMontoFinal(String idPedido, double porcentajeDescuento, double costoEnvio) {
        PedidoComponente componente = buscarPedido(idPedido);
        if (porcentajeDescuento > 0) {
            componente = new DescuentoPorcentajeDecorator(componente, porcentajeDescuento);
        }
        if (costoEnvio > 0) {
            componente = new RecargoEnvioDecorator(componente, costoEnvio);
        }
        return componente;
    }

    public void procesarPagoPedido(String idPedido, String metodoPago, double porcentajeDescuento, double costoEnvio) {
        Pedido pedido = buscarPedido(idPedido);
        PedidoComponente pedidoCalculado = calcularMontoFinal(idPedido, porcentajeDescuento, costoEnvio);
        double montoFinal = pedidoCalculado.calcularTotal();

        System.out.println("Detalle a cobrar: " + pedidoCalculado.obtenerDescripcion());
        System.out.printf("Monto final calculado: S/ %.2f%n", montoFinal);

        ProcesadorPago procesador = PagoFactory.crearProcesador(metodoPago);
        boolean exito = procesador.procesarPago(idPedido, montoFinal);
        if (exito) {
            pedido.pagar();
        }
    }

    public void enviarPedido(String idPedido) {
        buscarPedido(idPedido).enviar();
    }

    public void cancelarPedido(String idPedido) {
        buscarPedido(idPedido).cancelar();
    }

    private Pedido buscarPedido(String idPedido) {
        Pedido pedido = repositorioPedidos.get(idPedido);
        if (pedido == null) {
            throw new IllegalArgumentException("No existe el pedido con ID: " + idPedido);
        }
        return pedido;
    }

    private final Map<String, ItemPedido> catalogoProductos = new LinkedHashMap<>();

    public void inicializarCatalogo() {
        catalogoProductos.put("1", new ItemPedido("Teclado Mecánico", 1, 250.00));
        catalogoProductos.put("2", new ItemPedido("Mouse Inalámbrico", 1, 75.00));
        catalogoProductos.put("3", new ItemPedido("Monitor 24\"", 1, 600.00));
        catalogoProductos.put("4", new ItemPedido("Audífonos Gamer", 1, 180.00));
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- CATÁLOGO DE PRODUCTOS DISPONIBLES ---");
        for (Map.Entry<String, ItemPedido> entry : catalogoProductos.entrySet()) {
            ItemPedido p = entry.getValue();
            System.out.printf("%s. %s - S/ %.2f%n", entry.getKey(), p.getProducto(), p.getPrecioUnitario());
        }
    }

    public ItemPedido obtenerProductoCatalogo(String codigo) {
        return catalogoProductos.get(codigo);
    }

    public Pedido buscarPedidoPublico(String idPedido) {
        return buscarPedido(idPedido);
    }
}
