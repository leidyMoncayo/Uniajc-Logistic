package com.uniajc.logistics.state;

public class Pagado extends EstadoBase {

    @Override
    public void preparar(ContextoEstado contexto) {
        contexto.transicionarA(new EnPreparacion());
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