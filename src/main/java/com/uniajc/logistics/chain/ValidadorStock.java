package com.uniajc.logistics.chain;

import com.uniajc.logistics.model.Pedido;

public class ValidadorStock extends ValidadorPedido {
    @Override
    public boolean validar(Pedido pedido) {
        if (!pedido.isStockDisponible()) {
            pedido.rechazar("Rechazado por falta de stock disponible.");
            return false;
        }
        return pasarAlSiguiente(pedido);
    }
}