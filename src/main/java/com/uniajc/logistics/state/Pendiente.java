
package com.uniajc.logistics.state;

public class Pendiente extends EstadoBase {

    @Override
    public void pagar(ContextoEstado contexto) {
        contexto.transicionarA(new Pagado());
    }

    @Override
    public void cancelar(ContextoEstado contexto) {
        contexto.transicionarA(new Cancelado());
    }

    @Override
    public void validarModificacionAdministrativa() {
        // Se permiten modificaciones administrativas.
    }
    @Override
    public void validarCambioEstrategia() {
    // Se permite cambiar el envio antes del pago.
    }
}
