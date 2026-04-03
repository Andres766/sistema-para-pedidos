package com.tuempresa.pagos.model.envio;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Representa un envío exprés.
 * 
 * Aplicando Herencia.
 */
@Entity
@Table(name = "envios_expres")
public class EnvioExpres extends Envio {

    public EnvioExpres() {}

    public EnvioExpres(double peso, double volumen) {
        super(peso, volumen);
    }

    @Override
    public double calcularCosto() {
        return Math.max(peso, volumen) * 8000;
    }

    @Override
    public String getTipo() {
        return "EXPRES";
    }
}
