
package com.uniajc.logistics.command;

import com.uniajc.logistics.model.Cliente;
import com.uniajc.logistics.model.Pedido;
import com.uniajc.logistics.model.Producto;
import com.uniajc.logistics.exception.TransicionInvalidaException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CommandTest {

    private Pedido pedido;
    private HistorialComandos historial;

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

        historial = new HistorialComandos();
    }

    @Test
    void debeAplicarDescuento() {

        historial.ejecutar(
            new AplicarDescuentoCommand(pedido, 15000)
        );

        assertEquals(15000, pedido.getDescuento(), 0.01);
        assertEquals(85000, pedido.calcularTotal(), 0.01);
    }

    @Test
    void debeDeshacerDescuento() {

        pedido.setDescuento(5000);

        historial.ejecutar(
            new AplicarDescuentoCommand(pedido, 15000)
        );

        historial.deshacer();

        assertEquals(5000, pedido.getDescuento(), 0.01);
    }

    @Test
    void debeCambiarDireccion() {

        historial.ejecutar(
            new CambiarDireccionCommand(
                pedido, "Puerto Tejada"
            )
        );

        assertEquals(
            "Puerto Tejada",
            pedido.getDireccionEntrega()
        );
    }

    @Test
    void debeDeshacerCambioDireccion() {

        historial.ejecutar(
            new CambiarDireccionCommand(
                pedido, "Puerto Tejada"
            )
        );

        historial.deshacer();

        assertEquals("Cali", pedido.getDireccionEntrega());
    }

    @Test
    void debeDeshacerEnOrdenLIFO() {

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
        assertEquals(15000, pedido.getDescuento(), 0.01);

        historial.deshacer();

        assertEquals(0, pedido.getDescuento(), 0.01);
        assertEquals(0, historial.cantidadComandos());
    }

    @Test
    void debeRechazarUndoDespuesDelEnvio() {

        historial.ejecutar(
            new AplicarDescuentoCommand(pedido, 15000)
        );

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> historial.deshacer()
        );

        assertEquals(15000, pedido.getDescuento(), 0.01);
        assertEquals(1, historial.cantidadComandos());
    }

    @Test
    void debeRechazarComandoDespuesDelEnvio() {

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();

        assertThrows(
            TransicionInvalidaException.class,
            () -> historial.ejecutar(
                new CambiarDireccionCommand(
                    pedido, "Puerto Tejada"
                )
            )
        );

        assertEquals("Cali", pedido.getDireccionEntrega());
        assertEquals(0, historial.cantidadComandos());
    }

    @Test
    void debeRechazarUndoConHistorialVacio() {

        assertThrows(
            IllegalStateException.class,
            () -> historial.deshacer()
        );
    }
}
