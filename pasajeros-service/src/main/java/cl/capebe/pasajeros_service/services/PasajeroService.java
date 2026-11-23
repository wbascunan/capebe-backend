package cl.capebe.pasajeros_service.services;

import java.util.List;
import java.util.Optional;

import cl.capebe.pasajeros_service.entities.Pasajero;

public interface PasajeroService {

    List<Pasajero> obtenerTodos();

    Optional<Pasajero> obtenerPorId(Long id);

    Pasajero crear(Pasajero pasajero);
}
