package com.tuempresa.pagos.model.envio;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Representa un envío por dron.
 * 
 * Aplicando Herencia.
 */
@Entity
@Table(name = "envios_dron")
public class EnvioPorDron extends Envio {

    public EnvioPorDron() {}

    public EnvioPorDron(double peso, double volumen) {
        super(peso, volumen);
    }

    @Override
    public double calcularCosto() {
        return Math.max(peso, volumen) * 20000;
    }

    @Override
    public String getTipo() {
        return "POR_DRON";
    }
}
