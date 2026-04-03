package com.tuempresa.pagos.model.usuario;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

/**
 * Representa a un usuario en el sistema.
 * 
 * Aplicando Encapsulamiento y Ocultamiento.
 * Mapeado como @Entity para persistencia en base de datos.
 */
@Entity
@Table(name = "usuarios")
public class Usuario {
    @Id
    private Long id;
    private String nombre;
    private String email;
    private String direccion;

    // Constructor vacío requerido por JPA
    public Usuario() {}

    public Usuario(Long id, String nombre, String email, String direccion) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.direccion = direccion;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getEmail() {
        return email;
    }

    public String getDireccion() {
        return direccion;
    }

    // Setters controlados
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
