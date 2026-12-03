package com.uniajc.logistics;

import com.uniajc.logistics.chain.ValidadorCobertura;
import com.uniajc.logistics.chain.ValidadorFraude;
import com.uniajc.logistics.chain.ValidadorPedido;
import com.uniajc.logistics.chain.ValidadorStock;
import com.uniajc.logistics.exception.PedidoException;
import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.observer.AuditoriaLogger;
import com.uniajc.logistics.observer.BodegaListener;
import com.uniajc.logistics.observer.ClienteNotificador;
import com.uniajc.logistics.strategy.EnvioExpress;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FlujoCompletoTest {

    @Test
    void testIntegracionCompletaDeExtremoAExtremo() {
        ValidadorPedido cadena = new ValidadorStock();
        cadena.setSiguiente(new ValidadorFraude())
              .setSiguiente(new ValidadorCobertura());

        ClienteNotificador clienteNotificador = new ClienteNotificador();
        BodegaListener bodegaListener = new BodegaListener();
        AuditoriaLogger auditoriaLogger = new AuditoriaLogger();

        Pedido pedido = new Pedido("PED-999", "Sebastian", "Cali", 200000.0, 4.0, true, true, true);
        pedido.registrarObserver(clienteNotificador);
        pedido.registrarObserver(bodegaListener);
        pedido.registrarObserver(auditoriaLogger);

        assertTrue(cadena.validar(pedido));
        assertEquals(218000.0, pedido.calcularTotal(), 0.01);

        pedido.setEstrategiaEnvio(new EnvioExpress());
        assertEquals(233000.0, pedido.calcularTotal(), 0.01);

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertEquals("Entregado", pedido.getEstadoActual().getNombreEstado());
        assertEquals(4, clienteNotificador.getNotificaciones().size());
        assertEquals(4, auditoriaLogger.getRegistros().size());
        assertEquals(1, bodegaListener.getOrdenesAlistamiento().size());

        assertThrows(PedidoException.class, pedido::cancelar);
        assertEquals(4, auditoriaLogger.getRegistros().size());
    }

    @Test
    void testFlujoRechazadoNoPermiteTransicionesNiDisparaObservadores() {
        ValidadorPedido cadena = new ValidadorStock();
        cadena.setSiguiente(new ValidadorFraude())
              .setSiguiente(new ValidadorCobertura());

        ClienteNotificador clienteNotificador = new ClienteNotificador();
        Pedido pedidoRechazado = new Pedido("PED-998", "Nuevo", "Medellín", 900000.0, 1.0, true, false, true);
        pedidoRechazado.registrarObserver(clienteNotificador);

        assertFalse(cadena.validar(pedidoRechazado));
        assertThrows(PedidoException.class, pedidoRechazado::pagar);
        assertEquals("Pendiente", pedidoRechazado.getEstadoActual().getNombreEstado());
        assertTrue(clienteNotificador.getNotificaciones().isEmpty());
    }
}