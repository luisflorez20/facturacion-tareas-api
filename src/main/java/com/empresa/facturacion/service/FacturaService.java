package com.empresa.facturacion.service;

import com.empresa.facturacion.dto.FacturaDTO;
import com.empresa.facturacion.dto.FacturaDetalleRequest;
import com.empresa.facturacion.dto.FacturaRequest;
import com.empresa.facturacion.entity.Factura;
import com.empresa.facturacion.entity.FacturaDetalle;
import com.empresa.facturacion.exception.ResourceNotFoundException;
import com.empresa.facturacion.repository.FacturaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de negocio de Factura. Gestiona el ciclo de vida de la factura
 * y el cálculo automático del total a partir de sus detalles.
 */
@Service
@Transactional(readOnly = true)
public class FacturaService {

    private final FacturaRepository facturaRepository;

    public FacturaService(FacturaRepository facturaRepository) {
        this.facturaRepository = facturaRepository;
    }

    public List<FacturaDTO> listarTodas() {
        return facturaRepository.findAll().stream()
                .map(FacturaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public FacturaDTO obtenerPorId(Long id) {
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + id));
        return FacturaDTO.fromEntity(factura);
    }

    @Transactional
    public FacturaDTO crear(FacturaRequest request) {
        Factura factura = Factura.builder()
                .numero(request.getNumero())
                .cliente(request.getCliente())
                .fecha(request.getFecha())
                .estado(Factura.Estado.BORRADOR)
                .build();

        for (FacturaDetalleRequest d : request.getDetalles()) {
            FacturaDetalle detalle = FacturaDetalle.builder()
                    .producto(d.getProducto())
                    .cantidad(d.getCantidad())
                    .precioUnitario(d.getPrecioUnitario())
                    .build();
            factura.agregarDetalle(detalle);
        }

        factura.recalcularTotal();
        return FacturaDTO.fromEntity(facturaRepository.save(factura));
    }

    @Transactional
    public FacturaDTO emitir(Long id) {
        Factura factura = facturaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Factura no encontrada con id: " + id));
        if (factura.getEstado() != Factura.Estado.BORRADOR) {
            throw new IllegalArgumentException("Solo se pueden emitir facturas en estado BORRADOR");
        }
        factura.setEstado(Factura.Estado.EMITIDA);
        return FacturaDTO.fromEntity(facturaRepository.save(factura));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!facturaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Factura no encontrada con id: " + id);
        }
        facturaRepository.deleteById(id);
    }
}