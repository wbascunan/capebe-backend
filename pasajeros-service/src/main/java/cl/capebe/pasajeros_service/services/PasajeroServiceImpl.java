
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

    @Override
    public Optional<Pasajero> actualizar(Long id, Pasajero datos) {

        return pasajeroRepository.findById(id).map(p -> {

            p.setCedulaIdentidad(datos.getCedulaIdentidad());
            p.setNombreCompleto(datos.getNombreCompleto());
            p.setCategoria(datos.getCategoria());
            p.setPeso(datos.getPeso());

            // La firma solo cambia si se envia una nueva.
            if (datos.getEstadoConsentimiento() != null) {
                p.setEstadoConsentimiento(datos.getEstadoConsentimiento());
            }
            if (datos.getFirma() != null && !datos.getFirma().isEmpty()) {
                p.setFirma(datos.getFirma());
            }

            return pasajeroRepository.save(p);
        });
    }

    @Override
    public boolean eliminar(Long id) {

        if (!pasajeroRepository.existsById(id)) {
            return false;
        }

        pasajeroRepository.deleteById(id);
        return true;
    }
}
