package cl.capebe.vuelos_service.services;

import java.util.List;
import java.util.Optional;

import cl.capebe.vuelos_service.entities.Vuelo;

public interface VueloService {

    List<Vuelo> obtenerTodos();

    Optional<Vuelo> obtenerPorId(Long id);

    Vuelo crear(Vuelo vuelo);
}
