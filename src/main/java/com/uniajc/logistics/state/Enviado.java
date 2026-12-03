package com.uniajc.logistics.state;

/** Una vez enviado, solo puede entregarse: cancelar lanza TransicionInvalidaException. */
public class Enviado extends EstadoBase {

    @Override
    public void entregar(ContextoEstado contexto) {
        contexto.transicionarA(new Entregado());
    }
}
