package com.mycompany.implementacionpatrones.Factory;

public class PedidoFactory {
    public static Pedido crearPedido(String tipo, String id) {
        if (tipo.equalsIgnoreCase("Nacional")) {
            return new PedidoNacional(id);
        } else if (tipo.equalsIgnoreCase("Internacional")) {
            return new PedidoInternacional(id);
        }
        throw new IllegalArgumentException("Tipo de pedido no soportado.");
    }
}