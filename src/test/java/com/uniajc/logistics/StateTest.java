package com.uniajc.logistics;

import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StateTest {

    @Test
    void testNoPermitePrepararNiPagarPedidoNoAprobado() {
        Pedido pedido = new Pedido("PED-200", "Sebastian", "Cali", 100000.0, 2.0, true, true, true);

        // No puede pasar a EnPreparacion si está Pendiente
        assertThrows(PedidoException.class, pedido::preparar);

        // Tampoco puede pagarse si no ha sido aprobado por la cadena de validación
        assertThrows(PedidoException.class, pedido::pagar);
    }

    @Test
    void testNoPermiteCancelarPedidoEnviado() {
        Pedido pedido = new Pedido("PED-201", "David", "Bogotá", 150000.0, 4.0, true, true, true);
        pedido.aprobar();
        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertEquals("Enviado", pedido.getEstadoActual().getNombreEstado());
        assertThrows(PedidoException.class, pedido::cancelar);
    }

    @Test
    void testEstadoEntregadoEsTerminal() {
        Pedido pedido = new Pedido("PED-202", "Tatiana", "Medellín", 200000.0, 1.5, true, true, true);
        pedido.aprobar();
        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals("Entregado", pedido.getEstadoActual().getNombreEstado());
        assertThrows(PedidoException.class, pedido::cancelar);
        assertThrows(PedidoException.class, pedido::pagar);
        assertThrows(PedidoException.class, pedido::preparar);
    }

    @Test
    void testTransicionesExitosasDisparanNotificacionesYOrdenBodegaSoloEnPagado() {
        Pedido pedido = new Pedido("PED-203", "Cliente VIP", "Cali", 300000.0, 3.0, true, true, true);
        List<String> transicionesRegistradas = new ArrayList<>();
        List<String> ordenesBodega = new ArrayList<>();

        pedido.registrarObserver((p, anterior, nuevo) -> {
            transicionesRegistradas.add(anterior.getNombreEstado() + "->" + nuevo.getNombreEstado());
            if (nuevo.requiereOrdenAlistamiento()) {
                ordenesBodega.add(p.getId());
            }
        });

        pedido.aprobar();
        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals(4, transicionesRegistradas.size());
        assertEquals(1, ordenesBodega.size());
        assertEquals("PED-203", ordenesBodega.get(0));
    }
}