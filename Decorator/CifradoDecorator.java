package com.mycompany.implementacionpatrones.Decorator;

public class CifradoDecorator extends NotificadorDecorator {
    public CifradoDecorator(Notificador wrappee) {
        super(wrappee);
    }

    @Override
    public void enviar(String mensaje) {
        String mensajeCifrado = "***" + mensaje.toUpperCase() + "*** (Cifrado)";
        super.enviar(mensajeCifrado);
    }
}
