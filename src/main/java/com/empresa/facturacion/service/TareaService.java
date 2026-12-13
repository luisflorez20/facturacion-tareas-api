package com.empresa.facturacion.service;

import com.empresa.facturacion.dto.TareaDTO;
import com.empresa.facturacion.dto.TareaRequest;
import com.empresa.facturacion.entity.Tarea;
import com.empresa.facturacion.exception.ResourceNotFoundException;
import com.empresa.facturacion.repository.TareaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de negocio de Tarea con operaciones CRUD.
 */
@Service
@Transactional(readOnly = true)
public class TareaService {

    private final TareaRepository tareaRepository;

    public TareaService(TareaRepository tareaRepository) {
        this.tareaRepository = tareaRepository;
    }

    public List<TareaDTO> listarTodas() {
        return tareaRepository.findAll().stream()
                .map(TareaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public List<TareaDTO> listarPorEstado(Tarea.Estado estado) {
        return tareaRepository.findByEstado(estado).stream()
                .map(TareaDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TareaDTO obtenerPorId(Long id) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        return TareaDTO.fromEntity(tarea);
    }

    @Transactional
    public TareaDTO crear(TareaRequest request) {
        Tarea tarea = Tarea.builder()
                .titulo(request.getTitulo())
                .descripcion(request.getDescripcion())
                .estado(request.getEstado() != null ? request.getEstado() : Tarea.Estado.PENDIENTE)
                .prioridad(request.getPrioridad() != null ? request.getPrioridad() : Tarea.Prioridad.MEDIA)
                .fechaVencimiento(request.getFechaVencimiento())
                .build();
        return TareaDTO.fromEntity(tareaRepository.save(tarea));
    }

    @Transactional
    public TareaDTO actualizar(Long id, TareaRequest request) {
        Tarea tarea = tareaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Tarea no encontrada con id: " + id));
        tarea.setTitulo(request.getTitulo());
        tarea.setDescripcion(request.getDescripcion());
        tarea.setEstado(request.getEstado());
        tarea.setPrioridad(request.getPrioridad());
        tarea.setFechaVencimiento(request.getFechaVencimiento());
        return TareaDTO.fromEntity(tareaRepository.save(tarea));
    }

    @Transactional
    public void eliminar(Long id) {
        if (!tareaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Tarea no encontrada con id: " + id);
        }
        tareaRepository.deleteById(id);
    }
}