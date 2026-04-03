package com.tuempresa.pagos.model.envio;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import javax.persistence.*;

/**
 * Representa una abstracción de un envío en el sistema.
 * 
 * Aplicando Abstracción.
 * Mapeado como @Entity con estrategia InheritanceType.JOINED para soportar polimorfismo en BD.
 */
@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "tipo"
)
@JsonSubTypes({
    @JsonSubTypes.Type(value = EnvioEstandar.class, name = "ESTANDAR"),
    @JsonSubTypes.Type(value = EnvioExpres.class, name = "EXPRES"),
    @JsonSubTypes.Type(value = EnvioInternacional.class, name = "INTERNACIONAL"),
    @JsonSubTypes.Type(value = EnvioPorDron.class, name = "POR_DRON")
})
@Entity
@Table(name = "envios")
@Inheritance(strategy = InheritanceType.JOINED)
public abstract class Envio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    protected double peso;
    protected double volumen;

    public Envio() {}

    public Envio(double peso, double volumen) {
        this.peso = peso;
        this.volumen = volumen;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public double getVolumen() {
        return volumen;
    }

    public void setVolumen(double volumen) {
        this.volumen = volumen;
    }

    /**
     * Método abstracto que permite calcular el costo según el tipo de envío.
     */
    public abstract double calcularCosto();

    /**
     * Devuelve el tipo de envío como String.
     */
    public abstract String getTipo();
}
