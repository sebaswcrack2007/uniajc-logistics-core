package com.uniajc.logistics.observer;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.state.EstadoPedido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ClienteNotificador implements PedidoObserver {
    private final List<String> notificaciones = new ArrayList<>();

    @Override
    public void actualizar(Pedido pedido, EstadoPedido estadoAnterior, EstadoPedido estadoNuevo) {
        String mensaje = "[Notificación Cliente - " + pedido.getCliente() + "] Pedido " + pedido.getId()
                + " cambió de " + estadoAnterior.getNombreEstado()
                + " a " + estadoNuevo.getNombreEstado() + ".";
        notificaciones.add(mensaje);
        System.out.println(mensaje);
    }

    public List<String> getNotificaciones() {
        return Collections.unmodifiableList(notificaciones);
    }
}