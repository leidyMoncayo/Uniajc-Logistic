package com.uniajc.logistics.validation;

import java.util.HashSet;
import java.util.Set;

public class RedLogisticaEnMemoria implements RedLogistica {

    private final Set<String> destinosCubiertos = new HashSet<>();

    public RedLogisticaEnMemoria con(String destino) {
        destinosCubiertos.add(destino);
        return this;
    }

    @Override
    public boolean tieneRuta(String destino) {
        return destinosCubiertos.contains(destino);
    }
}