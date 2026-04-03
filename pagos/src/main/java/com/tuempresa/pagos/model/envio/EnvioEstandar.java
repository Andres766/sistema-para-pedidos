package com.tuempresa.pagos.model.envio;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Representa un envío estándar.
 * 
 * Aplicando Herencia.
 */
@Entity
@Table(name = "envios_estandar")
public class EnvioEstandar extends Envio {

    public EnvioEstandar() {}

    public EnvioEstandar(double peso, double volumen) {
        super(peso, volumen);
    }

    @Override
    public double calcularCosto() {
        return Math.max(peso, volumen) * 5000;
    }

    @Override
    public String getTipo() {
        return "ESTANDAR";
    }
}
