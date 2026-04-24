package com.mycompany.implementacionpatrones.Strategy;

class EnvioProgramado implements EstrategiaEnvio {
    @Override
    public double calcularCosto(double distancia, double peso) {
        return (distancia * 0.3) + (peso * 0.8); // Más económico
    }
}
