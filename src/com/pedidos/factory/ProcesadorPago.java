
package com.pedidos.factory;

public interface ProcesadorPago {
    String getTipoPago();
    boolean procesarPago(String idPedido, double monto);
}
