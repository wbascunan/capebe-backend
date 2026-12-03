package cl.capebe.asignaciones_service.services;

import java.util.List;
import java.util.Optional;

import cl.capebe.asignaciones_service.entities.Asignacion;

public interface AsignacionService {

    List<Asignacion> obtenerTodos();

    Optional<Asignacion> obtenerPorId(Long id);

    Asignacion crear(Asignacion asignacion);

    // Borra las asignaciones de un pasajero. Devuelve cuantas borro.
    int eliminarPorPasajero(Long pasajeroId);
}
