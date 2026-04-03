package com.tuempresa.pagos.model.transaccion;

import javax.persistence.Entity;
import javax.persistence.Table;

/**
 * Representa un reembolso de una transacción.
 * 
 * Aplicando Herencia (un Reembolso "ES UNA" Transacción).
 * Mapeado como @Entity para persistencia.
 */
@Entity
@Table(name = "reembolsos")
public class Reembolso extends Transaccion {

    private String motivo;

    // Constructor vacío requerido por JPA
    public Reembolso() {}

    public Reembolso(Long id, double monto, String motivo) {
        super(id, monto);
        this.motivo = motivo;
    }

    public String getMotivo() {
        return motivo;
    }

    /**
     * Implementación específica de procesar para un Reembolso.
     * 
     * Aplicando Polimorfismo.
     */
    @Override
    public void procesar() {
        if (this.getEstado().equals("REEMBOLSADO")) {
            throw new IllegalStateException("El reembolso ya fue procesado.");
        }
        super.setEstadoInterno("REEMBOLSADO");
    }

    // Setter requerido por JPA
    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}
