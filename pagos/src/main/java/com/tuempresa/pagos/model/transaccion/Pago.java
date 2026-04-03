package com.tuempresa.pagos.model.transaccion;

import javax.persistence.Entity;
import javax.persistence.Table;
import java.time.LocalDate;

/**
 * Representa un pago en el sistema.
 * 
 * Requerimientos del taller:
 * - Todos los atributos privados.
 * - Sin setters públicos para estado o monto.
 * - Método procesarPago() público.
 * 
 * Mapeado como @Entity para persistencia.
 */
@Entity
@Table(name = "pagos")
public class Pago extends Transaccion {

    private String pedidoAsociado;

    // Constructor vacío requerido por JPA
    public Pago() {}

    public Pago(Long id, double monto, String pedidoAsociado) {
        super(id, monto); // Llama al constructor base para validaciones
        this.pedidoAsociado = pedidoAsociado;
    }

    // Getters públicos (Encapsulamiento)
    public String getPedidoAsociado() { return pedidoAsociado; }

    /**
     * Requerimiento del taller: método público procesarPago().
     * El estado solo puede cambiarse desde dentro de la clase.
     */
    public void procesarPago() {
        if (this.getEstado().equals("PROCESADO")) {
            throw new IllegalStateException("El pago ya fue procesado anteriormente.");
        }
        super.setEstadoInterno("PROCESADO");
    }

    @Override
    public void procesar() {
        procesarPago();
    }

    // Setters requeridos por JPA
    public void setPedidoAsociado(String pedidoAsociado) {
        this.pedidoAsociado = pedidoAsociado;
    }
}
