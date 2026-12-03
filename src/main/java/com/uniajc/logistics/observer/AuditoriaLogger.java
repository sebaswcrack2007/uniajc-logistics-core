package com.uniajc.logistics.observer;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.state.EstadoPedido;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AuditoriaLogger implements PedidoObserver {
    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
    private final List<String> registros = new ArrayList<>();

    @Override
    public void actualizar(Pedido pedido, EstadoPedido estadoAnterior, EstadoPedido estadoNuevo) {
        String timestamp = LocalDateTime.now().format(FORMATO_FECHA);
        String log = "[AUDITORÍA " + timestamp + "] Pedido: " + pedido.getId()
                + " | Anterior: " + estadoAnterior.getNombreEstado()
                + " -> Nuevo: " + estadoNuevo.getNombreEstado();
        registros.add(log);
        System.out.println(log);
    }

    public List<String> getRegistros() {
        return Collections.unmodifiableList(registros);
    }
}