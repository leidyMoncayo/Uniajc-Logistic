package com.uniajc.logistics.validation;

/** Puerto que indica si un cliente ya tiene compras previas. */
public interface HistorialClientes {

    boolean tieneHistorial(String clienteId);
}
