
package com.mycompany.implementacionpatrones.Decorator;

abstract class NotificadorDecorator implements Notificador {
    protected Notificador wrappee;

    public NotificadorDecorator(Notificador wrappee) {
        this.wrappee = wrappee;
    }

    @Override
    public void enviar(String mensaje) {
        wrappee.enviar(mensaje);
    }
}
