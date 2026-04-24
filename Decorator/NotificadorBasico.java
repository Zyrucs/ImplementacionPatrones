package com.mycompany.implementacionpatrones.Decorator;

public class NotificadorBasico implements Notificador {
    @Override
    public void enviar(String mensaje) {
        System.out.println("Enviando notificación: " + mensaje);
    }
}