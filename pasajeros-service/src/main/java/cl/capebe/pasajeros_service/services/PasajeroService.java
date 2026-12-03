package cl.capebe.pasajeros_service.services;

import java.util.List;
import java.util.Optional;

import cl.capebe.pasajeros_service.entities.Pasajero;

public interface PasajeroService {

    List<Pasajero> obtenerTodos();

    Optional<Pasajero> obtenerPorId(Long id);

    Pasajero crear(Pasajero pasajero);

    // Actualiza los datos del pasajero. Vacio si no existe.
    Optional<Pasajero> actualizar(Long id, Pasajero datos);

    // Elimina el pasajero. false si no existe.
    boolean eliminar(Long id);
}
