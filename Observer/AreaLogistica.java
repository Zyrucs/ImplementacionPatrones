package com.mycompany.implementacionpatrones.Observer;
import com.mycompany.implementacionpatrones.Decorator.Notificador;

public class AreaLogistica implements Observador {
    private Notificador notificador;

    public AreaLogistica(Notificador notificador) {
        this.notificador = notificador;
    }

    @Override
    public void actualizar(String estado) {
        notificador.enviar("Un pedido ha cambiado al estado: " + estado);
    }
}