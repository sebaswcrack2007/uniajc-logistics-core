package com.uniajc.logistics.observer;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.state.EstadoPedido;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class BodegaListener implements PedidoObserver {
    private final List<String> ordenesAlistamiento = new ArrayList<>();

    @Override
    public void actualizar(Pedido pedido, EstadoPedido estadoAnterior, EstadoPedido estadoNuevo) {
        if (estadoNuevo.requiereOrdenAlistamiento()) {
            String orden = "[Orden Bodega] Iniciar alistamiento del pedido " + pedido.getId()
                    + " con destino a " + pedido.getDestino() + ".";
            ordenesAlistamiento.add(orden);
            System.out.println(orden);
        }
    }

    public List<String> getOrdenesAlistamiento() {
        return Collections.unmodifiableList(ordenesAlistamiento);
    }
}