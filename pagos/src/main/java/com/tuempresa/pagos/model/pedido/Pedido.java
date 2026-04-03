package com.tuempresa.pagos.model.pedido;

import com.tuempresa.pagos.model.envio.Envio;
import com.tuempresa.pagos.model.transaccion.Pago;
import com.tuempresa.pagos.model.transaccion.Transaccion;
import com.tuempresa.pagos.model.usuario.Usuario;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Representa un pedido completo en el sistema.
 * 
 * Aplicando Modularidad e Integración de componentes.
 * Mapeado como @Entity para persistencia.
 */
@Entity
@Table(name = "pedidos")
public class Pedido {
    @Id
    private Long id;

    @ManyToOne
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "pedido_id")
    private List<DetallePedido> detalles;

    private LocalDateTime fecha;
    private String estado; // PENDIENTE, PAGADO, ENVIADO, CANCELADO

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "envio_id")
    private Envio envio;

    // Usamos Any para soportar polimorfismo de Transaccion (Pago/Reembolso)
    // Para simplificar en este taller, lo mapearemos como una relación genérica si es posible,
    // o simplemente como una relación a la clase base si usamos @MappedSuperclass (aunque @MappedSuperclass no permite relaciones directas).
    // Dado que Transaccion es @MappedSuperclass, no podemos tener una relación @OneToOne a ella directamente.
    // Como alternativa para el taller, guardaremos el pago como un objeto Pago específico si es lo más común.
    
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "pago_id")
    private Pago pago;

    // Constructor vacío requerido por JPA
    public Pedido() {}

    public Pedido(Long id, Usuario usuario) {
        this.id = id;
        this.usuario = usuario;
        this.detalles = new ArrayList<>();
        this.fecha = LocalDateTime.now();
        this.estado = "PENDIENTE";
    }

    public Long getId() { return id; }
    public Usuario getUsuario() { return usuario; }
    public List<DetallePedido> getDetalles() { return new ArrayList<>(detalles); } // Ocultamiento
    public LocalDateTime getFecha() { return fecha; }
    public String getEstado() { return estado; }
    public Envio getEnvio() { return envio; }
    public Pago getPago() { return pago; }

    public void agregarDetalle(DetallePedido detalle) {
        this.detalles.add(detalle);
    }

    public void setEnvio(Envio envio) {
        this.envio = envio;
    }

    public void setPago(Pago pago) {
        this.pago = pago;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setId(Long id) { this.id = id; }
    public void setUsuario(Usuario usuario) { this.usuario = usuario; }
    public void setDetalles(List<DetallePedido> detalles) { this.detalles = detalles; }
    public void setFecha(LocalDateTime fecha) { this.fecha = fecha; }

    public double calcularTotal() {
        double total = 0;
        if (detalles != null) {
            for (DetallePedido detalle : detalles) {
                total += detalle.getSubtotal();
            }
        }
        if (envio != null) {
            total += envio.calcularCosto();
        }
        return total;
    }
}
