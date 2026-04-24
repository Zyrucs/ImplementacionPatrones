package com.mycompany.implementacionpatrones.Strategy;

// 2. STRATEGY: Cálculo de costo de envío
public interface EstrategiaEnvio {
    double calcularCosto(double distancia, double peso);
}

