package com.uniajc.logistics;

import com.uniajc.logistics.chain.ValidadorCobertura;
import com.uniajc.logistics.chain.ValidadorFraude;
import com.uniajc.logistics.chain.ValidadorPedido;
import com.uniajc.logistics.chain.ValidadorStock;
import com.uniajc.logistics.model.Pedido;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ChainOfResponsibilityTest {

    @Test
    void testPedidoValidoCruzaTodaLaCadena() {
        ValidadorPedido cadena = new ValidadorStock();
        cadena.setSiguiente(new ValidadorFraude())
              .setSiguiente(new ValidadorCobertura());

        Pedido pedido = new Pedido("PED-100", "David", "Cali", 250000.0, 3.0, true, false, true);

        boolean resultado = cadena.validar(pedido);

        assertTrue(resultado);
        assertTrue(pedido.isAprobado());
        assertEquals("", pedido.getMotivoRechazo());
    }

    @Test
    void testRechazoEnFraudeDetieneFlujoYNoEjecutaTercerEslabon() {
        ValidadorPedido cadena = new ValidadorStock();
        ValidadorPedido fraude = new ValidadorFraude();

        // Tercer eslabón espía: si llega a ejecutarse, la prueba falla automáticamente
        ValidadorPedido eslabonEspia = new ValidadorPedido() {
            @Override
            public boolean validar(Pedido pedido) {
                fail("El tercer eslabón nunca debió ejecutarse tras un rechazo en Fraude.");
                return false;
            }
        };

        cadena.setSiguiente(fraude).setSiguiente(eslabonEspia);

        // Stock válido (true), pero monto sospechoso ($600.000) sin historial (false)
        Pedido pedidoSospechoso = new Pedido("PED-101", "Cliente Nuevo", "Medellín", 600000.0, 2.0, true, false, true);

        boolean resultado = cadena.validar(pedidoSospechoso);

        assertFalse(resultado);
        assertFalse(pedidoSospechoso.isAprobado());
        assertEquals("Rechazado por alerta de fraude: monto sospechoso sin historial previo.", pedidoSospechoso.getMotivoRechazo());
    }

    @Test
    void testRechazoEnPrimerEslabonPorFaltaDeStock() {
        ValidadorPedido cadena = new ValidadorStock();
        cadena.setSiguiente(new ValidadorFraude())
              .setSiguiente(new ValidadorCobertura());

        Pedido sinStock = new Pedido("PED-102", "Tatiana", "Cali", 50000.0, 1.0, false, true, true);

        assertFalse(cadena.validar(sinStock));
        assertFalse(sinStock.isAprobado());
        assertEquals("Rechazado por falta de stock disponible.", sinStock.getMotivoRechazo());
    }
}