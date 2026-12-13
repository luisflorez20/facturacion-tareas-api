package com.empresa.facturacion.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

/**
 * DTO de entrada para crear/actualizar una Factura, incluyendo sus detalles.
 */
public class FacturaRequest {

    @NotBlank(message = "El número de factura es obligatorio")
    @Size(max = 30)
    private String numero;

    @NotBlank(message = "El cliente es obligatorio")
    @Size(max = 100)
    private String cliente;

    @NotNull(message = "La fecha es obligatoria")
    private LocalDate fecha;

    @NotEmpty(message = "Debe incluir al menos un detalle")
    @Valid
    private List<FacturaDetalleRequest> detalles;

    // Getters y setters
    public String getNumero() { return numero; }
    public void setNumero(String numero) { this.numero = numero; }

    public String getCliente() { return cliente; }
    public void setCliente(String cliente) { this.cliente = cliente; }

    public LocalDate getFecha() { return fecha; }
    public void setFecha(LocalDate fecha) { this.fecha = fecha; }

    public List<FacturaDetalleRequest> getDetalles() { return detalles; }
    public void setDetalles(List<FacturaDetalleRequest> detalles) { this.detalles = detalles; }
}