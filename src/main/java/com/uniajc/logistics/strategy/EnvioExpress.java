package com.uniajc.logistics.strategy;

import com.uniajc.logistics.model.Pedido;

public class EnvioExpress implements EstrategiaEnvio {
    private static final double TARIFA_BASE = 10000.0;
    private static final double MULTIPLICADOR_EXPRESS = 1.8;
    private static final double RECARGO_PRIORIDAD = 15000.0;

    @Override
    public double calcularCostoEnvio(Pedido pedido) {
        return (TARIFA_BASE * MULTIPLICADOR_EXPRESS) + RECARGO_PRIORIDAD;
    }
}