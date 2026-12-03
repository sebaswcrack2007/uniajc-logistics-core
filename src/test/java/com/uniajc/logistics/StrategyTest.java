package com.uniajc.logistics;

import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.strategy.EnvioEstandar;
import com.uniajc.logistics.strategy.EnvioExpress;
import com.uniajc.logistics.strategy.EnvioInternacional;
import com.uniajc.logistics.strategy.EstrategiaEnvio;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class StrategyTest {

    @Test
    void testCambioDinamicoEstrategiaEnvio() {
        Pedido pedido = new Pedido("PED-001", "Sebastian", "Cali", 100000.0, 5.0, true, true, true);

        // Estándar por defecto: 10000 + (2000 * 5) = 20000 -> Total: 120000
        assertEquals(120000.0, pedido.calcularTotal(), 0.01);

        // Cambio dinámico a Express: (10000 * 1.8) + 15000 = 33000 -> Total: 133000
        pedido.setEstrategiaEnvio(new EnvioExpress());
        assertEquals(133000.0, pedido.calcularTotal(), 0.01);

        // Cambio dinámico a Internacional: 50000 + (100000 * 0.15) = 65000 -> Total: 165000
        pedido.setEstrategiaEnvio(new EnvioInternacional());
        assertEquals(165000.0, pedido.calcularTotal(), 0.01);
    }

    @Test
    void testCumplimientoOCPNuevaEstrategiaSinModificarPedido() {
        Pedido pedido = new Pedido("PED-002", "Tatiana", "Bogotá", 80000.0, 2.0, true, true, true);

        // Nueva estrategia creada sin tocar Pedido ni las estrategias existentes (Retiro en Punto = $0)
        EstrategiaEnvio retiroEnPunto = p -> 0.0;
        pedido.setEstrategiaEnvio(retiroEnPunto);

        assertEquals(80000.0, pedido.calcularTotal(), 0.01);
    }
}