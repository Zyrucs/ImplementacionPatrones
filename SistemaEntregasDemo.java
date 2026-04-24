package com.mycompany.implementacionpatrones;
import com.mycompany.implementacionpatrones.Singleton.ConfiguracionSistema;
import com.mycompany.implementacionpatrones.Strategy.EnvioExpress;
import com.mycompany.implementacionpatrones.Factory.Pedido;
import com.mycompany.implementacionpatrones.Factory.PedidoFactory;
import com.mycompany.implementacionpatrones.Decorator.CifradoDecorator;
import com.mycompany.implementacionpatrones.Decorator.LoggingDecorator;
import com.mycompany.implementacionpatrones.Observer.Observador;
import com.mycompany.implementacionpatrones.Decorator.Notificador;
import com.mycompany.implementacionpatrones.Decorator.NotificadorBasico;
import com.mycompany.implementacionpatrones.Decorator.ReintentoDecorator;
import com.mycompany.implementacionpatrones.Observer.AreaLogistica;
import com.mycompany.implementacionpatrones.Observer.Cliente;

public class SistemaEntregasDemo {
    public static void main(String[] args) {

        // 1. Probando Singleton (Configuración Global)
        ConfiguracionSistema config = ConfiguracionSistema.getInstance();
        System.out.println("Impuesto global actual: " + (config.getImpuestoGlobal() * 100) + "%");

        // 2. Probando Decorator (Configurando notificaciones complejas)
        // Cliente quiere notificaciones básicas con Logging
        Notificador notificadorCliente = new LoggingDecorator(new NotificadorBasico());
        // Logística 
        Notificador notificadorLogistica = new LoggingDecorator(
                new ReintentoDecorator(
                        new CifradoDecorator(new NotificadorBasico())
                )
        );

        // 3. Probando Observer
        Observador cliente = new Cliente("Juan Pérez", notificadorCliente);
        Observador logistica = new AreaLogistica(notificadorLogistica);

        // 4. Probando Factory (Creación de pedidos)
        Pedido pedido = PedidoFactory.crearPedido("NACIONAL", "PED-001");
        
        // Suscribimos a los observadores al pedido
        pedido.agregarObservador(cliente);
        pedido.agregarObservador(logistica);

        // 5. Probando Strategy (Cálculo de costo inicial con envío Estándar)
        System.out.println("\nCosto de envío actual (Estándar): $" + pedido.calcularTotal(10, 5));

        // DEMOSTRACIÓN: Cambio de Estado
        pedido.setEstado("Preparando envio");

        // DEMOSTRACIÓN: Cambio dinámico de estrategia de envío
        // El cliente tiene prisa y actualiza su método de envío a EXPRESS
        pedido.setEstrategia(new EnvioExpress());
        System.out.println("Nuevo costo de envío (Express): $" + pedido.calcularTotal(10, 5));

        // DEMOSTRACIÓN: Nuevo cambio de estado
        pedido.setEstado("ENVIADO");
    }
}