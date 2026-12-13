package com.empresa.facturacion.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad Factura: representa un documento de facturación con sus detalles.
 * El cálculo del total se deriva de los detalles asociados.
 */
@Entity
@Table(name = "facturas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Factura {

    public enum Estado {
        BORRADOR, EMITIDA, PAGADA, ANULADA
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 30)
    private String numero;

    @Column(nullable = false, length = 100)
    private String cliente;

    @Column(nullable = false)
    private LocalDate fecha;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private Estado estado = Estado.BORRADOR;

    @Column(precision = 12, scale = 2)
    private BigDecimal total = BigDecimal.ZERO;

    @OneToMany(mappedBy = "factura", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<FacturaDetalle> detalles = new ArrayList<>();

    @CreationTimestamp
    private LocalDateTime fechaCreacion;

    /**
     * Recalcula el total sumando los subtotales de los detalles.
     */
    public void recalcularTotal() {
        this.total = detalles.stream()
                .map(FacturaDetalle::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void agregarDetalle(FacturaDetalle detalle) {
        detalle.setFactura(this);
        this.detalles.add(detalle);
    }
}