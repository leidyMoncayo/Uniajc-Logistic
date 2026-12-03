package com.uniajc.logistics.validation;

import java.util.HashSet;
import java.util.Set;

public class HistorialClientesEnMemoria implements HistorialClientes {

    private final Set<String> clientesConHistorial = new HashSet<>();

    public HistorialClientesEnMemoria con(String clienteId) {
        clientesConHistorial.add(clienteId);
        return this;
    }

    @Override
    public boolean tieneHistorial(String clienteId) {
        return clientesConHistorial.contains(clienteId);
    }
}