package com.uniajc.logistics.validation;

/** Puerto de consulta de inventario (en producción sería un servicio o repositorio). */
public interface Inventario {

    int unidadesDisponibles(String nombreProducto);
}
