
package cl.capebe.pasajeros_service.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.capebe.pasajeros_service.entities.Pasajero;
import cl.capebe.pasajeros_service.repository.PasajeroRepository;

@Service
public class PasajeroServiceImpl implements PasajeroService {

    private final PasajeroRepository pasajeroRepository;

    public PasajeroServiceImpl(
            PasajeroRepository pasajeroRepository) {
        this.pasajeroRepository = pasajeroRepository;
    }

    @Override
    public List<Pasajero> obtenerTodos() {
        return pasajeroRepository.findAll();
    }

    @Override
    public Optional<Pasajero> obtenerPorId(Long id) {
        return pasajeroRepository.findById(id);
    }

    @Override
    public Pasajero crear(Pasajero pasajero) {
        return pasajeroRepository.save(pasajero);
    }
}
