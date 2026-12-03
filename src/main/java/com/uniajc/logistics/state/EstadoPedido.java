package com.uniajc.logistics.state;

import com.uniajc.logistics.model.Pedido;

public interface EstadoPedido {
    void pagar(Pedido pedido);
    void preparar(Pedido pedido);
    void enviar(Pedido pedido);
    void entregar(Pedido pedido);
    void cancelar(Pedido pedido);
    String getNombreEstado();

    default boolean requiereOrdenAlistamiento() {
        return false;
    }
}