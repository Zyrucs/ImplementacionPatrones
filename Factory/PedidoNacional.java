package com.mycompany.implementacionpatrones.Factory;
import com.mycompany.implementacionpatrones.Strategy.EnvioEstandar;

class PedidoNacional extends Pedido {
    public PedidoNacional(String id) {
        this.id = id;
        this.estrategia = new EnvioEstandar(); // Por defecto
    }
}