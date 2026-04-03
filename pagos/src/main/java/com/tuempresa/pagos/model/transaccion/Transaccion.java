package com.tuempresa.pagos.model.transaccion;

import javax.persistence.*;
import java.time.LocalDate;

/**
 * Representa una abstracción de cualquier transacción financiera en el sistema.
 * 
 * Aplicando el concepto de Abstracción: modelamos únicamente las características 
 * esenciales de una entidad, ocultando detalles innecesarios.
 * 
 * Mapeado como @MappedSuperclass para que las subclases hereden las columnas en base de datos.
 */
@MappedSuperclass
public abstract class Transaccion {
    @Id
    private Long id;
    private double monto;
    private LocalDate fecha;
    private String estado;

    // Constructor vacío requerido por JPA
    public Transaccion() {}

    public Transaccion(Long id, double monto) {
        if (!esMontoValido(monto)) {
            throw new IllegalArgumentException("El monto debe ser mayor que cero.");
        }
        this.id = id;
        this.monto = monto;
        this.fecha = LocalDate.now();
        this.estado = "PENDIENTE";
    }

    // Getters públicos para el exterior
    public Long getId() { return id; }
    public double getMonto() { return monto; }
    public LocalDate getFecha() { return fecha; }
    public String getEstado() { return estado; }

    // Método para cambiar el estado (usado internamente o por subclases)
    protected void setEstadoInterno(String estado) {
        this.estado = estado;
    }

    // Validación privada (Encapsulamiento de lógica)
    private boolean esMontoValido(double monto) {
        return monto > 0;
    }

    // Setters requeridos por JPA (Encapsulamiento controlado)
    public void setId(Long id) { this.id = id; }
    public void setMonto(double monto) { this.monto = monto; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }
    public void setEstado(String estado) { this.estado = estado; }

    /**
     * Método abstracto que será implementado por clases concretas.
     */
    public abstract void procesar();
}
