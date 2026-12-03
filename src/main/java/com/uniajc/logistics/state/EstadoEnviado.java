package com.uniajc.logistics.state;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;

public class EstadoEnviado implements EstadoPedido {
    @Override
    public void pagar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya fue pagado y enviado.");
    }

    @Override
    public void preparar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya fue enviado.");
    }

    @Override
    public void enviar(Pedido pedido) {
        throw new PedidoException("Transición inválida: el pedido ya se encuentra Enviado.");
    }

    @Override
    public void entregar(Pedido pedido) {
        pedido.cambiarEstado(new EstadoEntregado());
    }

    @Override
    public void cancelar(Pedido pedido) {
        throw new PedidoException("Transición inválida: un pedido Enviado no puede ser cancelado.");
    }

    @Override
    public String getNombreEstado() {
        return "Enviado";
    }
}