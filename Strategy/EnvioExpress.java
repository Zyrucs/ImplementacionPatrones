package com.mycompany.implementacionpatrones.Strategy;

public class EnvioExpress implements EstrategiaEnvio {
    @Override
    public double calcularCosto(double distancia, double peso) {
        return (distancia * 1.0) + (peso * 2.0) + 15.0; // Tarifa base alta
    }
}