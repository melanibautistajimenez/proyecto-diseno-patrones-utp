
package com.pedidos.factory;

public class PagoYapePlin implements ProcesadorPago{
    @Override
    public String getTipoPago() { return "BILLETERA DIGITAL (YAPE/PLIN)"; }

    @Override
    public boolean procesarPago(String idPedido, double monto) {
        System.out.printf("[Pago Yape/Plin] Validando QR por S/ %.2f para Pedido #%s... CONFIRMADO.%n", monto, idPedido);
        return true;
    }
}
