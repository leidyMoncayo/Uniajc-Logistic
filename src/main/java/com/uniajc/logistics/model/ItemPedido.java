package com.uniajc.logistics.model;

public record ItemPedido(Producto producto, int cantidad) {

    public double subtotal() {
        return producto.precio() * cantidad;
    }

    public double pesoTotalKg() {
        return producto.pesoKg() * cantidad;
    }
}

