
package com.mycompany.implementacionpatrones.Decorator;

public  class LoggingDecorator extends NotificadorDecorator {
    public LoggingDecorator(Notificador wrappee) {
        super(wrappee);
    }

    @Override
    public void enviar(String mensaje) {
        System.out.println("Registrando evento");
        super.enviar(mensaje);
    }
}
