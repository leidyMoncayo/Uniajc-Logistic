package com.uniajc.logistics.validation;

import java.util.HashMap;
import java.util.Map;

public class InventarioEnMemoria implements Inventario {

    private final Map<String, Integer> existencias = new HashMap<>();

    public InventarioEnMemoria con(String producto, int unidades) {
        existencias.put(producto, unidades);
        return this;
    }

    @Override
    public int unidadesDisponibles(String nombreProducto) {
        return existencias.getOrDefault(nombreProducto, 0);
    }
}
