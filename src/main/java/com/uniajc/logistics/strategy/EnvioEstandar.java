package com.uniajc.logistics.strategy;

/** Estándar: tarifa base fija + costo por peso. */
public class EnvioEstandar implements EstrategiaEnvio {

    private final double tarifaBase;
    private final double costoPorKg;

    public EnvioEstandar(double tarifaBase, double costoPorKg) {
        this.tarifaBase = tarifaBase;
        this.costoPorKg = costoPorKg;
    }

    @Override
    public double calcularCosto(double pesoTotalKg, String destino) {
        return tarifaBase + costoPorKg * pesoTotalKg;
    }
}

