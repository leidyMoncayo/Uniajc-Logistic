package com.uniajc.logistics.state;

public class EnPreparacion extends EstadoBase {

    @Override
    public void enviar(ContextoEstado contexto) {
        contexto.transicionarA(new Enviado());
    }

    @Override
    public void cancelar(ContextoEstado contexto) {
        contexto.transicionarA(new Cancelado());
    }
    @Override
    public void validarModificacionAdministrativa() {
    // Se permiten modificaciones administrativas.
}
}
