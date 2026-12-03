
package com.uniajc.logistics.app;

import com.uniajc.logistics.model.*;
import com.uniajc.logistics.validation.*;
import com.uniajc.logistics.strategy.*;
import com.uniajc.logistics.observer.*;
import com.uniajc.logistics.state.Pagado;
import com.uniajc.logistics.command.*;

public class Main {

    public static void main(String[] args) {

        System.out.println("====================================");
        System.out.println("       UNIAJC LOGISTICS CORE");
        System.out.println("====================================");

        // Crear cliente y pedido
        Cliente cliente = new Cliente(
            "C001", 
            "Cliente de prueba",
            "cliente@correo.com"
        );

        Pedido pedido = new Pedido("P001", cliente);

        pedido.agregarItem(
            new Producto("Teclado", 100000, 1.0),
            1
        );

        pedido.setDireccionEntrega("Cali");

        // OBSERVER
        ClienteNotificador notificador =
            new ClienteNotificador();

        BodegaListener bodega = new BodegaListener();

        AuditoriaLogger auditoria = new AuditoriaLogger();

        pedido.suscribir(notificador);
        pedido.suscribir(auditoria);
        pedido.suscribirA(Pagado.class, bodega);

        // STRATEGY
        System.out.println("\n--- STRATEGY ---");

        pedido.setEstrategiaEnvio(
            new EnvioEstandar(8000, 2000)
        );

        System.out.println(
            "Total envio estandar: $" + pedido.calcularTotal()
        );

        pedido.setEstrategiaEnvio(
            new EnvioExpress(8000, 4000)
        );

        System.out.println(
            "Total envio express: $" + pedido.calcularTotal()
        );

        // COMMAND
        System.out.println("\n--- COMMAND ---");

        HistorialComandos historial = new HistorialComandos();

        historial.ejecutar(
            new AplicarDescuentoCommand(pedido, 15000)
        );

        System.out.println(
            "Total con descuento: $" + pedido.calcularTotal()
        );

        historial.ejecutar(
            new CambiarDireccionCommand(
                pedido, "Puerto Tejada"
            )
        );

        System.out.println(
            "Nueva direccion: " + pedido.getDireccionEntrega()
        );

        historial.deshacer();

        System.out.println(
            "Direccion restaurada: " +
            pedido.getDireccionEntrega()
        );

        // CHAIN OF RESPONSIBILITY
        System.out.println("\n--- VALIDACION ---");

        InventarioEnMemoria inventario =
            new InventarioEnMemoria()
                .con("Teclado", 10);

        HistorialClientesEnMemoria clientes =
            new HistorialClientesEnMemoria()
                .con("C001");

        RedLogisticaEnMemoria red =
            new RedLogisticaEnMemoria()
                .con("Cali")
                .con("Puerto Tejada");

        ValidadorPedido cadena = new ConstructorCadena()
            .agregar(new ValidadorStock(inventario))
            .agregar(new ValidadorFraude(500000, clientes))
            .agregar(new ValidadorCobertura(red))
            .construir();

        ResultadoValidacion resultado = cadena.validar(pedido);

        if (!resultado.aprobado()) {
            System.out.println(
                "Pedido rechazado: " + resultado.motivo()
            );
            return;
        }

        System.out.println("Pedido aprobado correctamente");

        // STATE
        System.out.println("\n--- STATE Y OBSERVER ---");

        System.out.println(
            "Estado inicial: " + pedido.getEstado().nombre()
        );

        pedido.pagar();
        pedido.preparar();
        pedido.enviar();
        pedido.entregar();

        // Resultados de bodega
        System.out.println("\n--- BODEGA ---");

        bodega.getOrdenesDeAlistamiento()
            .forEach(System.out::println);

        // Historial de auditoria
        System.out.println("\n--- AUDITORIA ---");

        auditoria.getHistorial()
            .forEach(registro -> System.out.println(
                registro.momento() + " | " +
                registro.estadoAnterior() + " -> " +
                registro.estadoNuevo()
            ));

        // Resumen final
        System.out.println("\n====================================");

        System.out.println(
            "Estado final: " + pedido.getEstado().nombre()
        );

        System.out.println(
            "Total final: $" + pedido.calcularTotal()
        );

        System.out.println(
            "Notificaciones enviadas: " +
            notificador.getMensajesEnviados().size()
        );

        System.out.println(
            "Ordenes de bodega: " +
            bodega.getOrdenesDeAlistamiento().size()
        );

        System.out.println("====================================");
    }
}
