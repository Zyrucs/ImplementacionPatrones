
package com.mycompany.implementacionpatrones.Singleton;

public class ConfiguracionSistema {
    private static ConfiguracionSistema instancia;
    private double impuestoGlobal = 0.19; //IVA de nuestro pais :(  

    private ConfiguracionSistema() {
        // Constructor privado para evitar instanciación externa
    }

    public static ConfiguracionSistema getInstance() {
        if (instancia == null) {
            instancia = new ConfiguracionSistema();
        }
        return instancia;
    }

    public double getImpuestoGlobal() {
        return impuestoGlobal;
    }

    public void setImpuestoGlobal(double impuestoGlobal) {
        this.impuestoGlobal = impuestoGlobal;
    }
}