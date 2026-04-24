package com.mycompany.implementacionpatrones.Factory;
import com.mycompany.implementacionpatrones.Observer.Observador;
import com.mycompany.implementacionpatrones.Strategy.EstrategiaEnvio;
import com.mycompany.implementacionpatrones.Singleton.ConfiguracionSistema;
import java.util.ArrayList;
import java.util.List;

public abstract class Pedido {
    protected String id;
    protected String estado = "CREADO";
    protected EstrategiaEnvio estrategia;
    private List<Observador> observadores = new ArrayList<>();

    public void agregarObservador(Observador o) {
        observadores.add(o);
    }

    public void setEstado(String estado) {
        System.out.println("\nCambio de estado: " + estado );
        this.estado = estado;
        notificarObservadores();
    }

    private void notificarObservadores() {
        for (Observador o : observadores) {
            o.actualizar(this.estado);
        }
    }

    public void setEstrategia(EstrategiaEnvio nuevaEstrategia) {
        System.out.println("\nCambiando estrategia de envío.");
        this.estrategia = nuevaEstrategia;
    }

    public double calcularTotal(double distancia, double peso) {
        double costoBase = estrategia.calcularCosto(distancia, peso);
        double impuestos = costoBase * ConfiguracionSistema.getInstance().getImpuestoGlobal();
        return costoBase + impuestos;
    }
}