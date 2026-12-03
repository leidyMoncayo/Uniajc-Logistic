
package com.uniajc.logistics.integration;

import com.uniajc.logistics.model.*;
import com.uniajc.logistics.command.*;
import com.uniajc.logistics.validation.*;
import com.uniajc.logistics.strategy.*;
import com.uniajc.logistics.observer.*;
import com.uniajc.logistics.state.*;
import com.uniajc.logistics.exception.TransicionInvalidaException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class IntegracionTest {

    private Pedido pedido;
    private InventarioEnMemoria inventario;
    private HistorialClientesEnMemoria clientes;
    private RedLogisticaEnMemoria red;
    private ValidadorPedido cadena;

    @BeforeEach
    void configurar() {

        Cliente cliente = new Cliente(
            "C001",
            "Cliente de prueba",
            "cliente@correo.com"
        );

        pedido = new Pedido("P001", cliente);

        pedido.agregarItem(
            new Producto("Teclado", 100000, 1.0),
            1
        );

        pedido.setDireccionEntrega("Cali");

        inventario = new InventarioEnMemoria()
            .con("Teclado", 10);

        clientes = new HistorialClientesEnMemoria()
            .con("C001");

        red = new RedLogisticaEnMemoria()
            .con("Cali")
            .con("Puerto Tejada");

        cadena = new ConstructorCadena()
            .agregar(new ValidadorStock(inventario))
            .agregar(new ValidadorFraude(500000, clientes))
            .agregar(new ValidadorCobertura(red))
            .construir();
    }

    @Test
    void debeProcesarPedidoCompleto() {

        // OBSERVER
        ClienteNotificador notificador =
            new ClienteNotificador();

        BodegaListener bodega = new BodegaListener();

        AuditoriaLogger auditoria = new AuditoriaLogger();

        pedido.suscribir(notificador);
        pedido.suscribir(auditoria);
        pedido.suscribirA(Pagado.class, bodega);

        // STRATEGY
        pedido.setEstrategiaEnvio(
            new EnvioEstandar(8000, 2000)
        );

        assertEquals(
            110000, pedido.calcularTotal(), 0.01
        );

        pedido.setEstrategiaEnvio(
            new EnvioExpress(8000, 4000)
        );

        assertEquals(
            118400, pedido.calcularTotal(), 0.01
        );

        // COMMAND
        HistorialComandos historial = new HistorialComandos();

        historial.ejecutar(
            new AplicarDescuentoCommand(pedido, 15000)
        );

        historial.ejecutar(
            new CambiarDireccionCommand(
                pedido, "Puerto Tejada"
            )
        );

        historial.deshacer();

        assertEquals("Cali", pedido.getDireccionEntrega());

        assertEquals(
            103400, pedido.calcularTotal(), 0.01
        );

        // CHAIN OF RESPONSIBILITY
        ResultadoValidacion resultado = cadena.validar(pedido);

        assertTrue(resultado.aprobado());

        // STATE
        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        // Verificar resultado final
        assertEquals(
            "Entregado", pedido.getEstado().nombre()
        );

        assertEquals(
            4, notificador.getMensajesEnviados().size()
        );

        assertEquals(
            1, bodega.getOrdenesDeAlistamiento().size()
        );

        assertEquals(
            4, auditoria.getHistorial().size()
        );

        assertEquals(
            103400, pedido.calcularTotal(), 0.01
        );
    }

    @Test
    void debeRechazarPedidoSinStock() {

        inventario.con("Teclado", 0);

        ResultadoValidacion resultado = cadena.validar(pedido);

        assertFalse(resultado.aprobado());

        assertTrue(
            resultado.motivo().contains("Stock insuficiente")
        );

        assertEquals(
            "Pendiente", pedido.getEstado().nombre()
        );
    }

    @Test
    void debeRechazarPedidoSinCobertura() {

        pedido.setDireccionEntrega("Destino desconocido");

        ResultadoValidacion resultado = cadena.validar(pedido);

        assertFalse(resultado.aprobado());

        assertTrue(
            resultado.motivo().contains("Sin cobertura")
        );
    }

    @Test
    void debeBloquearCambioEnvioDespuesDelPago() {

        pedido.pagar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.setEstrategiaEnvio(
                new EnvioExpress(8000, 4000)
            )
        );
    }

    @Test
    void debePermitirNuevaEstrategiaSinModificarClases() {

        EstrategiaEnvio retiroEnPunto =
            (peso, destino) -> 3000;

        pedido.setEstrategiaEnvio(retiroEnPunto);

        assertEquals(
            103000, pedido.calcularTotal(), 0.01
        );
    }

    @Test
    void debeImpedirPreparacionSinPago() {

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.preparar()
        );

        assertEquals(
            "Pendiente", pedido.getEstado().nombre()
        );
    }

    @Test
    void debeImpedirCancelacionDespuesDelEnvio() {

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.cancelar()
        );

        assertEquals(
            "Enviado", pedido.getEstado().nombre()
        );
    }

    @Test
    void entregadoDebeSerEstadoTerminal() {

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.cancelar()
        );

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.setDescuento(5000)
        );

        assertThrows(
            TransicionInvalidaException.class,
            () -> pedido.setDireccionEntrega("Bogota")
        );
    }

    @Test
    void debeRechazarPedidoPorFraude() {

        Pedido sospechoso = new Pedido(
            "P002",
            new Cliente(
                "C002",
                "Cliente nuevo",
                "nuevo@correo.com"
            )
        );

        sospechoso.agregarItem(
            new Producto("Teclado", 100000, 1.0),
            6
        );

        sospechoso.setDireccionEntrega("Cali");

        ResultadoValidacion resultado =
            cadena.validar(sospechoso);

        assertFalse(resultado.aprobado());

        assertTrue(
            resultado.motivo().contains("Posible fraude")
        );
    }

    @Test
    void debeCalcularEnvioInternacional() {

        pedido.setEstrategiaEnvio(
            new EnvioInternacional(
                ZonaGeografica.AMERICA, 0.15
            )
        );

        assertEquals(
            51750, pedido.calcularCostoEnvio(), 0.01
        );

        assertEquals(
            151750, pedido.calcularTotal(), 0.01
        );
    }

}
