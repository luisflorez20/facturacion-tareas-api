package com.empresa.facturacion.dto;

import com.empresa.facturacion.entity.Factura;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

/**
 * DTO de respuesta de Factura. Incluye sus detalles desnormalizados para
 * la respuesta de la API.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacturaDTO {

    private Long id;
    private String numero;
    private String cliente;
    private LocalDate fecha;
    private Factura.Estado estado;
    private BigDecimal total;
    private List<FacturaDetalleDTO> detalles;
    private LocalDateTime fechaCreacion;

    public static FacturaDTO fromEntity(Factura factura) {
        return FacturaDTO.builder()
                .id(factura.getId())
                .numero(factura.getNumero())
                .cliente(factura.getCliente())
                .fecha(factura.getFecha())
                .estado(factura.getEstado())
                .total(factura.getTotal())
                .detalles(factura.getDetalles().stream()
                        .map(FacturaDetalleDTO::fromEntity)
                        .collect(Collectors.toList()))
                .fechaCreacion(factura.getFechaCreacion())
                .build();
    }
}