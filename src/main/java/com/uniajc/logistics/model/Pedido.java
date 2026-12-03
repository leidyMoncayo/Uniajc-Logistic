package com.uniajc.logistics.model;

import com.uniajc.logistics.observer.EventoCambioEstado;
import com.uniajc.logistics.observer.PedidoObserver;
import com.uniajc.logistics.observer.PublicadorEventos;
import com.uniajc.logistics.state.ContextoEstado;
import com.uniajc.logistics.state.EstadoPedido;
import com.uniajc.logistics.state.Pendiente;
import com.uniajc.logistics.strategy.EstrategiaEnvio;

import java.util.ArrayList;
import java.util.List;

/**
 * Contexto del patrón State y sujeto del patrón Observer.
 * No contiene condicionales sobre el estado: todo se delega en EstadoPedido.
 */
public class Pedido implements ContextoEstado {

    private final String id;
    private final Cliente cliente;
    private final List<ItemPedido> items = new ArrayList<>();
    private final PublicadorEventos publicador = new PublicadorEventos();

    private EstadoPedido estado = new Pendiente();
    // Estrategia por defecto: envío sin costo hasta que se elija una (Integrante B).
    private EstrategiaEnvio estrategiaEnvio = (pesoKg, destino) -> 0.0;
    private String direccionEntrega = "";
    private double descuento;

    public Pedido(String id, Cliente cliente) {
        this.id = id;
        this.cliente = cliente;
    }

    // ---- Ciclo de vida (patrón State): delegar en el estado actual ----

    public void pagar() {
        estado.pagar(this);
    }

    public void preparar() {
        estado.preparar(this);
    }

    public void enviar() {
        estado.enviar(this);
    }

    public void entregar() {
        estado.entregar(this);
    }

    public void cancelar() {
        estado.cancelar(this);
    }

    /** Invocado por los estados; emite el evento solo si la transición fue válida. */
    @Override
    public void transicionarA(EstadoPedido nuevoEstado) {
        EstadoPedido anterior = this.estado;
        this.estado = nuevoEstado;
        publicador.publicar(EventoCambioEstado.de(id, cliente.email(), anterior, nuevoEstado));
    }

    // ---- Suscripción (patrón Observer) ----

    public void suscribir(PedidoObserver observador) {
        publicador.suscribir(observador);
    }

    public void suscribirA(Class<? extends EstadoPedido> estadoDestino, PedidoObserver observador) {
        publicador.suscribirA(estadoDestino, observador);
    }

    // ---- Datos del pedido ----

    public void agregarItem(Producto producto, int cantidad) {
    estado.validarModificacionAdministrativa();
    items.add(new ItemPedido(producto, cantidad));
    }

    public double calcularSubtotal() {
        return items.stream().mapToDouble(ItemPedido::subtotal).sum();
    }

    public double calcularPesoTotalKg() {
        return items.stream().mapToDouble(ItemPedido::pesoTotalKg).sum();
    }

    public double calcularCostoEnvio() {
        return estrategiaEnvio.calcularCosto(calcularPesoTotalKg(), direccionEntrega);
    }

    public double calcularTotal() {
        return Math.max(0, calcularSubtotal() - descuento) + calcularCostoEnvio();
    }

    public String getId() {
        return id;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public List<ItemPedido> getItems() {
        return List.copyOf(items);
    }

    public EstrategiaEnvio getEstrategiaEnvio() {
        return estrategiaEnvio;
    }

    public void setEstrategiaEnvio(EstrategiaEnvio estrategiaEnvio) {
    estado.validarCambioEstrategia();
    this.estrategiaEnvio = estrategiaEnvio;
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }

    public void setDireccionEntrega(String direccionEntrega) {
    estado.validarModificacionAdministrativa();
    this.direccionEntrega = direccionEntrega;
    }

    public double getDescuento() {
        return descuento;
    }

    public void setDescuento(double descuento) {
    estado.validarModificacionAdministrativa();
    this.descuento = descuento;
    }
}

