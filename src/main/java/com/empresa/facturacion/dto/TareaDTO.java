package com.empresa.facturacion.dto;

import com.empresa.facturacion.entity.Tarea;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.time.LocalDate;
import java.time.LocalDateTime;

/**
 * DTO de respuesta de Tarea.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TareaDTO {

    private Long id;
    private String titulo;
    private String descripcion;
    private Tarea.Estado estado;
    private Tarea.Prioridad prioridad;
    private LocalDate fechaVencimiento;
    private LocalDateTime fechaCreacion;

    public static TareaDTO fromEntity(Tarea tarea) {
        return TareaDTO.builder()
                .id(tarea.getId())
                .titulo(tarea.getTitulo())
                .descripcion(tarea.getDescripcion())
                .estado(tarea.getEstado())
                .prioridad(tarea.getPrioridad())
                .fechaVencimiento(tarea.getFechaVencimiento())
                .fechaCreacion(tarea.getFechaCreacion())
                .build();
    }
}