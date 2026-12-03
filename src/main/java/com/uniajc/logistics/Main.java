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

public class Main {
    public static void main(String[] args) {
        System.out.println("=== UNIAJC LOGISTICS CORE - DEMOSTRACIÓN DE FLUJO COMPLETO ===\n");

        // 1. Configuración de la Cadena de Responsabilidad
        ValidadorPedido cadenaValidacion = new ValidadorStock();
        cadenaValidacion.setSiguiente(new ValidadorFraude())
                        .setSiguiente(new ValidadorCobertura());

        // 2. Configuración de Observadores
        ClienteNotificador clienteNotificador = new ClienteNotificador();
        BodegaListener bodegaListener = new BodegaListener();
        AuditoriaLogger auditoriaLogger = new AuditoriaLogger();

        // --- ESCENARIO A: Pedido rechazado en validación de fraude ---
        System.out.println(">>> ESCENARIO A: Pedido sospechoso rechazado en cadena");
        Pedido pedidoSospechoso = new Pedido("PED-501", "Cliente Nuevo", "Bogotá", 750000.0, 2.5, true, false, true);
        if (!cadenaValidacion.validar(pedidoSospechoso)) {
            System.out.println("Estado aprobación: " + pedidoSospechoso.isAprobado());
            System.out.println("Motivo registrado: " + pedidoSospechoso.getMotivoRechazo());
        }
        try {
            pedidoSospechoso.pagar();
        } catch (PedidoException e) {
            System.out.println("Excepción controlada al intentar pagar pedido rechazado: " + e.getMessage());
        }

        // --- ESCENARIO B: Pedido válido con cambio de estrategia y ciclo completo ---
        System.out.println("\n>>> ESCENARIO B: Flujo exitoso de extremo a extremo");
        Pedido pedidoValido = new Pedido("PED-502", "Sebastian", "Cali", 200000.0, 4.0, true, true, true);
        pedidoValido.registrarObserver(clienteNotificador);
        pedidoValido.registrarObserver(bodegaListener);
        pedidoValido.registrarObserver(auditoriaLogger);

        if (cadenaValidacion.validar(pedidoValido)) {
            System.out.println("Pedido " + pedidoValido.getId() + " aprobado por toda la cadena.");
            System.out.println("Total con Envío Estándar (defecto): $" + pedidoValido.calcularTotal());

            pedidoValido.setEstrategiaEnvio(new EnvioExpress());
            System.out.println("Total tras cambio dinámico a Envío Express: $" + pedidoValido.calcularTotal());

            System.out.println("\n--- Ejecutando transiciones de estado ---");
            pedidoValido.pagar();
            pedidoValido.preparar();
            pedidoValido.enviar();
            pedidoValido.entregar();
        }

        // --- ESCENARIO C: Intento de cancelación sobre estado terminal Entregado ---
        System.out.println("\n>>> ESCENARIO C: Validación de estado terminal");
        try {
            pedidoValido.cancelar();
        } catch (PedidoException e) {
            System.out.println("Excepción controlada capturada: " + e.getMessage());
        }

        System.out.println("\n=== RESUMEN DE AUDITORÍA ===");
        System.out.println("Notificaciones enviadas a cliente: " + clienteNotificador.getNotificaciones().size());
        System.out.println("Órdenes generadas en bodega: " + bodegaListener.getOrdenesAlistamiento().size());
        System.out.println("Eventos registrados en auditoría: " + auditoriaLogger.getRegistros().size());
    }
}