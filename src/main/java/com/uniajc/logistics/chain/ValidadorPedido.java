package com.uniajc.logistics.chain;

import com.uniajc.logistics.model.Pedido;

public abstract class ValidadorPedido {
    protected ValidadorPedido siguiente;

    public ValidadorPedido setSiguiente(ValidadorPedido siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    public abstract boolean validar(Pedido pedido);

    protected boolean pasarAlSiguiente(Pedido pedido) {
        if (this.siguiente == null) {
            pedido.aprobar();
            return true;
        }
        return this.siguiente.validar(pedido);
    }
}