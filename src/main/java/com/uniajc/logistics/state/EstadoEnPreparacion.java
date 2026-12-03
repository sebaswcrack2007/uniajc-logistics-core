package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;

public class EstadoEnPreparacion implements EstadoPedido {
    @Override
    public void pagar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya fue pagado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya está En Preparación.");
    }

    @Override
    public void enviar(Pedido pedido) {
        pedido.cambiarEstado(new EstadoEnviado());
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido debe pasar a Enviado antes de entregarse.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String getNombreEstado() {
        return "EnPreparacion";
    }
}