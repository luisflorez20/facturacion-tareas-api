package com.empresa.facturacion.repository;

import com.empresa.facturacion.entity.Tarea;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio de Tarea con consultas adicionales por estado y prioridad.
 */
@Repository
public interface TareaRepository extends JpaRepository<Tarea, Long> {

    List<Tarea> findByEstado(Tarea.Estado estado);

    List<Tarea> findByPrioridad(Tarea.Prioridad prioridad);
}