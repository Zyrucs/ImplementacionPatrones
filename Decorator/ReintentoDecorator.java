package com.mycompany.implementacionpatrones.Decorator;

public class ReintentoDecorator extends NotificadorDecorator {
    public ReintentoDecorator(Notificador wrappee) {
        super(wrappee);
    }

    @Override
    public void enviar(String mensaje) {
        try {
            super.enviar(mensaje);
        } catch (Exception e) {
            System.out.println("Fallo al enviar.");
            super.enviar(mensaje);
        }
    }
}