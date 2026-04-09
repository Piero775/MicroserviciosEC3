package com.example.ms_estadisticas.model;

public class TareaDTO {
    private Long id;
    private String titulo;
    private String descripcion;
    private String estado;
    private String username;
    private String fechaCreacion;

    // Constructor vacío
    public TareaDTO() {}

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(String fechaCreacion) { this.fechaCreacion = fechaCreacion; }
}