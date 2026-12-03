package com.uniajc.logistics.strategy;

import com.uniajc.logistics.model.Pedido;

public class EnvioEstandar implements EstrategiaEnvio {
    private static final double TARIFA_BASE = 10000.0;
    private static final double COSTO_POR_KG = 2000.0;

    @Override
    public double calcularCostoEnvio(Pedido pedido) {
        return TARIFA_BASE + (COSTO_POR_KG * pedido.getPesoKg());
    }
}