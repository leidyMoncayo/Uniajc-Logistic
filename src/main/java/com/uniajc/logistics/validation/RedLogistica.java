package com.uniajc.logistics.validation;

/** Puerto que indica si existe ruta logística hacia un destino. */
public interface RedLogistica {

    boolean tieneRuta(String destino);
}
