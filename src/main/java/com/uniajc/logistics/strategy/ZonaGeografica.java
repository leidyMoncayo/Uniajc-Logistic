package com.uniajc.logistics.strategy;

/**
 * Zonas de envío internacional. La tarifa vive en el propio enum, así que
 * obtenerla no requiere ningún switch.
 */
public enum ZonaGeografica {
    AMERICA(45_000),
    EUROPA(90_000),
    ASIA(120_000);

    private final double tarifa;

    ZonaGeografica(double tarifa) {
        this.tarifa = tarifa;
    }

    public double tarifa() {
        return tarifa;
    }
}
