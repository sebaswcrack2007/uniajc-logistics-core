package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;

public class EstadoCancelado implements EstadoPedido {
    @Override
    public void pagar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el estado Cancelado es terminal y no admite modificaciones.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el estado Cancelado es terminal y no admite modificaciones.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el estado Cancelado es terminal y no admite modificaciones.");
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el estado Cancelado es terminal y no admite modificaciones.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya se encuentra Cancelado.");
    }

    @Override
    public String getNombreEstado() {
        return "Cancelado";
    }
}