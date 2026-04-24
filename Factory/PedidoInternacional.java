package com.mycompany.implementacionpatrones.Factory;
import com.mycompany.implementacionpatrones.Strategy.EnvioExpress;

class PedidoInternacional extends Pedido {
    public PedidoInternacional(String id) {
        this.id = id;
        this.estrategia = new EnvioExpress(); // Por defecto
    }
}
