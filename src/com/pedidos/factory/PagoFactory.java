
package com.pedidos.factory;

public class PagoFactory {
    public static ProcesadorPago crearProcesador(String metodo) {
        if (metodo == null) {
            throw new IllegalArgumentException("El método de pago no puede ser nulo.");
        }
        switch (metodo.trim().toUpperCase()) {
            case "TARJETA":
                return new PagoTarjeta();
            case "YAPE":
            case "PLIN":
                return new PagoYapePlin();
            case "TRANSFERENCIA":
                return new PagoTransferencia();
            default:
                throw new IllegalArgumentException("Metodo de pago no soportado: " + metodo);
        }
    }
}
