package com.empresa.facturacion.dto;

import com.empresa.facturacion.entity.Tarea;
import jakarta.validation.constraints.*;
import java.time.LocalDate;

/**
 * DTO de entrada para crear/actualizar una Tarea.
 */
public class TareaRequest {

    @NotBlank(message = "El título es obligatorio")
    @Size(max = 150)
    private String titulo;

    @Size(max = 500)
    private String descripcion;

    private Tarea.Estado estado;

    private Tarea.Prioridad prioridad;

    private LocalDate fechaVencimiento;

    // Getters y setters
    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public Tarea.Estado getEstado() { return estado; }
    public void setEstado(Tarea.Estado estado) { this.estado = estado; }

    public Tarea.Prioridad getPrioridad() { return prioridad; }
    public void setPrioridad(Tarea.Prioridad prioridad) { this.prioridad = prioridad; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }
}