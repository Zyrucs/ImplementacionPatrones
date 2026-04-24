package com.mycompany.implementacionpatrones.Observer;
import com.mycompany.implementacionpatrones.Decorator.Notificador;

public class Cliente implements Observador {
    private String nombre;
    private Notificador notificador;

    public Cliente(String nombre, Notificador notificador) {
        this.nombre = nombre;
        this.notificador = notificador;
    }

    @Override
    public void actualizar(String estado) {
        notificador.enviar("Hola " + nombre + ", tu pedido ahora está: " + estado);
    }
}



