
package com.pedidos.factory;

public class PagoTarjeta implements ProcesadorPago{
    @Override
    public String getTipoPago() { return "TARJETA DE CREDITO/DEBITO"; }

    @Override
    public boolean procesarPago(String idPedido, double monto) {
        System.out.printf("[Pago Tarjeta] Procesando cobro de S/ %.2f para Pedido #%s... APROBADO.%n", monto, idPedido);
        return true;
    }
}
