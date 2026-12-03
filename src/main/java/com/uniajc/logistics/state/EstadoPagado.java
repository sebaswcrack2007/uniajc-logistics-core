package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;

public class EstadoPagado implements EstadoPedido {
    @Override
    public void pagar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya se encuentra Pagado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        pedido.cambiarEstado(new EstadoEnPreparacion());
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido debe pasar primero a En Preparación.");
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido no ha sido enviado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String getNombreEstado() {
        return "Pagado";
    }

    @Override
    public boolean requiereOrdenAlistamiento() {
        return true;
    }
}