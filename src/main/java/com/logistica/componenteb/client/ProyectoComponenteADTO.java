package com.logistica.componenteb.client;

/**
 * DTO para información de proyectos del Componente A
 */
public class ProyectoComponenteADTO {

    private Long id;
    private String nombre;
    private String codigoProyecto;
    private String estado;
    private String clienteResponsable;

    // Constructores
    public ProyectoComponenteADTO() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCodigoProyecto() { return codigoProyecto; }
    public void setCodigoProyecto(String codigoProyecto) { this.codigoProyecto = codigoProyecto; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getClienteResponsable() { return clienteResponsable; }
    public void setClienteResponsable(String clienteResponsable) { this.clienteResponsable = clienteResponsable; }
}
