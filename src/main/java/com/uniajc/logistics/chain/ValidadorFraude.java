package com.uniajc.logistics.chain;

import com.uniajc.logistics.model.Pedido;

public class ValidadorFraude extends ValidadorPedido {
    private static final double UMBRAL_FRAUDE = 500000.0;

    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.getMontoBase() <= 0) {
            pedido.rechazar("Rechazado por monto inválido.");
            return false;
        }
        if (pedido.getMontoBase() > UMBRAL_FRAUDE && !pedido.isClienteConHistorial()) {
            pedido.rechazar("Rechazado por alerta de fraude: monto sospechoso sin historial previo.");
            return false;
        }
        return pasarAlSiguiente(pedido);
    }
}