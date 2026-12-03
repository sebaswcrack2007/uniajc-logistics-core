package com.uniajc.logistics;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.observer.AuditoriaLogger;
import com.uniajc.logistics.observer.BodegaListener;
import com.uniajc.logistics.observer.ClienteNotificador;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

    @Test
    void testClienteNotificadorRecibeTodasLasTransiciones() {
        Pedido pedido = new Pedido("PED-300", "Schneider", "Cali", 180000.0, 2.5, true, true, true);
        ClienteNotificador clienteNotificador = new ClienteNotificador();
        pedido.registrarObserver(clienteNotificador);

        pedido.aprobar();
        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals(4, clienteNotificador.getNotificaciones().size());
        assertTrue(clienteNotificador.getNotificaciones().get(0).contains("Pendiente a Pagado"));
        assertTrue(clienteNotificador.getNotificaciones().get(3).contains("Enviado a Entregado"));
    }

    @Test
    void testBodegaListenerSoloReaccionaCuandoEstadoEsPagado() {
        Pedido pedido = new Pedido("PED-301", "Tatiana", "Bogotá", 220000.0, 4.0, true, true, true);
        BodegaListener bodegaListener = new BodegaListener();
        pedido.registrarObserver(bodegaListener);

        pedido.aprobar();
        assertEquals(0, bodegaListener.getOrdenesAlistamiento().size());

        pedido.pagar();
        assertEquals(1, bodegaListener.getOrdenesAlistamiento().size());
        assertTrue(bodegaListener.getOrdenesAlistamiento().get(0).contains("PED-301"));

        pedido.preparar();
        pedido.enviar();
        pedido.entregar();
        assertEquals(1, bodegaListener.getOrdenesAlistamiento().size());
    }

    @Test
    void testAuditoriaLoggerRegistraTimestampYEstados() {
        Pedido pedido = new Pedido("PED-302", "Sebastian", "Medellín", 95000.0, 1.0, true, true, true);
        AuditoriaLogger auditoriaLogger = new AuditoriaLogger();
        pedido.registrarObserver(auditoriaLogger);

        pedido.aprobar();
        pedido.pagar();
        pedido.cancelar();

        assertEquals(2, auditoriaLogger.getRegistros().size());
        String primerRegistro = auditoriaLogger.getRegistros().get(0);
        String segundoRegistro = auditoriaLogger.getRegistros().get(1);

        assertTrue(primerRegistro.contains("[AUDITORÍA 20"));
        assertTrue(primerRegistro.contains("Anterior: Pendiente -> Nuevo: Pagado"));
        assertTrue(segundoRegistro.contains("Anterior: Pagado -> Nuevo: Cancelado"));
    }
}