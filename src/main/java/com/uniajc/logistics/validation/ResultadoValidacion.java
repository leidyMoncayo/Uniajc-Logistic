package com.uniajc.logistics.validation;

/** Resultado de pasar un pedido por la cadena: aprobado o rechazado con el motivo exacto. */
public record ResultadoValidacion(boolean aprobado, String motivo) {

    public static ResultadoValidacion exitoso() {
        return new ResultadoValidacion(true, "");
    }

    public static ResultadoValidacion rechazado(String motivo) {
        return new ResultadoValidacion(false, motivo);
    }
}
