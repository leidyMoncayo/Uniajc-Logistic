package com.uniajc.logistics.strategy;

/**
 * Contrato del patrón Strategy (lo implementa el Integrante B).
 *
 * Recibe solo datos primitivos para que el paquete strategy NO dependa de
 * model.Pedido y se evite una dependencia circular (Pedido usa la estrategia).
 */
@FunctionalInterface
public interface EstrategiaEnvio {

    double calcularCosto(double pesoTotalKg, String destino);
}

