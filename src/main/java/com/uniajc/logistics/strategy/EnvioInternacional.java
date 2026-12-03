package com.uniajc.logistics.strategy;

/**
 * Internacional: tarifa de la zona geográfica + recargo arancelario
 * (porcentaje sobre esa tarifa, por ejemplo 0.15 = 15 %).
 */
public class EnvioInternacional implements EstrategiaEnvio {

    private final ZonaGeografica zona;
    private final double recargoArancelario;

    public EnvioInternacional(ZonaGeografica zona, double recargoArancelario) {
        this.zona = zona;
        this.recargoArancelario = recargoArancelario;
    }

    @Override
    public double calcularCosto(double pesoTotalKg, String destino) {
        return zona.tarifa() * (1 + recargoArancelario);
    }
}