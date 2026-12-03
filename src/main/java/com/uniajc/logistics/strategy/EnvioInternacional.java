package com.uniajc.logistics.strategy;

import com.uniajc.logistics.model.Pedido;

public class EnvioInternacional implements EstrategiaEnvio {
    private static final double TARIFA_ZONA_GEOGRAFICA = 50000.0;
    private static final double PORCENTAJE_ARANCEL = 0.15;

    @Override
    public double calcularCostoEnvio(Pedido pedido) {
        return TARIFA_ZONA_GEOGRAFICA + (pedido.getMontoBase() * PORCENTAJE_ARANCEL);
    }
}