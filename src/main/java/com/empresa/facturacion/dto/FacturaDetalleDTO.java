package com.empresa.facturacion.dto;

import com.empresa.facturacion.entity.FacturaDetalle;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;
import lombok.Builder;

import java.math.BigDecimal;

/**
 * DTO de un detalle de factura.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FacturaDetalleDTO {

    private Long id;
    private String producto;
    private Integer cantidad;
    private BigDecimal precioUnitario;
    private BigDecimal subtotal;

    public static FacturaDetalleDTO fromEntity(FacturaDetalle detalle) {
        return FacturaDetalleDTO.builder()
                .id(detalle.getId())
                .producto(detalle.getProducto())
                .cantidad(detalle.getCantidad())
                .precioUnitario(detalle.getPrecioUnitario())
                .subtotal(detalle.getSubtotal())
                .build();
    }
}