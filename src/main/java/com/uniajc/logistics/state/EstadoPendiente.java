package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;

public class EstadoPendiente implements EstadoPedido {
    @Override
    public void pagar(Pedido pedido) {
        if (!pedido.isAprobado()) {
            throw new PedidoException("No se puede pagar un pedido que no ha sido aprobado por la cadena de validación.");
        }
        pedido.cambiarEstado(new EstadoPagado());
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new PedidoException("Transición inválida: un pedido en estado Pendiente no puede pasar a En Preparación.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new PedidoException("Transición inválida: un pedido en estado Pendiente no puede ser enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        throw new PedidoException("Transición inválida: un pedido en estado Pendiente no puede ser entregado.");
    }

    @Override
    public void cancelar(Pedido pedido) {
        pedido.cambiarEstado(new EstadoCancelado());
    }

    @Override
    public String getNombreEstado() {
        return "Pendiente";
    }
}