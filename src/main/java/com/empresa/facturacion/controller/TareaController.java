package com.empresa.facturacion.controller;

import com.empresa.facturacion.dto.TareaDTO;
import com.empresa.facturacion.dto.TareaRequest;
import com.empresa.facturacion.entity.Tarea;
import com.empresa.facturacion.service.TareaService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/tareas")
public class TareaController {

    private final TareaService tareaService;

    public TareaController(TareaService tareaService) {
        this.tareaService = tareaService;
    }

    @GetMapping
    public ResponseEntity<List<TareaDTO>> listar() {
        return ResponseEntity.ok(tareaService.listarTodas());
    }

    @GetMapping("/estado/{estado}")
    public ResponseEntity<List<TareaDTO>> listarPorEstado(@PathVariable Tarea.Estado estado) {
        return ResponseEntity.ok(tareaService.listarPorEstado(estado));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TareaDTO> obtener(@PathVariable Long id) {
        return ResponseEntity.ok(tareaService.obtenerPorId(id));
    }

    @PostMapping
    public ResponseEntity<TareaDTO> crear(@Valid @RequestBody TareaRequest request) {
        return ResponseEntity.ok(tareaService.crear(request));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TareaDTO> actualizar(@PathVariable Long id,
                                               @Valid @RequestBody TareaRequest request) {
        return ResponseEntity.ok(tareaService.actualizar(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        tareaService.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}