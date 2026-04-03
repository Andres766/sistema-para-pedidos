package com.tuempresa.pagos.model.envio;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Representa un envío internacional.
 * 
 * Aplicando Herencia.
 */
@Entity
@Table(name = "envios_internacionales")
public class EnvioInternacional extends Envio {

    public EnvioInternacional() {}

    public EnvioInternacional(double peso, double volumen) {
        super(peso, volumen);
    }

    @Override
    public double calcularCosto() {
        return Math.max(peso, volumen) * 15000;
    }

    @Override
    public String getTipo() {
        return "INTERNACIONAL";
    }
}
