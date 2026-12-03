package com.uniajc.logistics.chain;

import com.uniajc.logistics.model.Pedido;

public class ValidadorCobertura extends ValidadorPedido {
    @Override
    public boolean validar(Pedido pedido) {
        if (!pedido.isZonaCoberturaValida()) {
            pedido.rechazar("Rechazado: destino fuera de cobertura logística.");
            return false;
        }
        return pasarAlSiguiente(pedido);
    }
}