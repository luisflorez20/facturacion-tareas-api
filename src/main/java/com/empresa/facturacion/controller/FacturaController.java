package com.empresa.facturacion.controller;

import com.empresa.facturacion.dto.FacturaDTO;
import com.empresa.facturacion.dto.FacturaRequest;
import com.empresa.facturacion.service.FacturaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/facturas")
public class FacturaController {

    private final FacturaService facturaService;

    public FacturaController(FacturaService facturaService) {
        this.facturaService = facturaService;
    }

    @GetMapping
    public ResponseEntity<List<FacturaDTO>> listar() {
        return ResponseEntity.ok(facturaService.listarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FacturaDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(facturaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<FacturaDTO> crear(@Valid @RequestBody FacturaRequest request) {
        return ResponseEntity.ok(facturaService.crear(request));
    }

    @PostMapping("/{id}/emitir")
    public ResponseEntity<FacturaDTO> emitir(@PathVariable Long id) {
        return ResponseEntity.ok(facturaService.emitir(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        facturaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}