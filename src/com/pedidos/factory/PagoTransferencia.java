
package com.pedidos.factory;

public class PagoTransferencia implements ProcesadorPago{
    @Override
    public String getTipoPago() { return "TRANSFERENCIA BANCARIA"; }

    @Override
    public boolean procesarPago(String idPedido, double monto) {
        System.out.printf("[Pago Transferencia] Verificando abono de S/ %.2f para Pedido #%s... VERIFICADO.%n", monto, idPedido);
        return true;
    }
}

