package com.uniajc.logistics.observer;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.state.EstadoPedido;

public interface PedidoObserver {
    void actualizar(Pedido pedido, EstadoPedido estadoAnterior, EstadoPedido estadoNuevo);
}