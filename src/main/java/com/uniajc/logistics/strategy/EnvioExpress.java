package com.uniajc.logistics.strategy;

/** Express: tarifa base ×1,8 + cargo por prioridad de despacho. */
public class EnvioExpress implements EstrategiaEnvio {

    static final double FACTOR_EXPRESS = 1.8;

    private final double tarifaBase;
    private final double cargoPrioridad;

    public EnvioExpress(double tarifaBase, double cargoPrioridad) {
        this.tarifaBase = tarifaBase;
        this.cargoPrioridad = cargoPrioridad;
    }

    @Override
    public double calcularCosto(double pesoTotalKg, String destino) {
        return tarifaBase * FACTOR_EXPRESS + cargoPrioridad;
    }
}
