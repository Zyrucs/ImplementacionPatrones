package com.mycompany.implementacionpatrones.Strategy;

public class EnvioEstandar implements EstrategiaEnvio {
    @Override
    public double calcularCosto(double distancia, double peso) {
        return (distancia * 0.5) + (peso * 1.0);
    }
}
