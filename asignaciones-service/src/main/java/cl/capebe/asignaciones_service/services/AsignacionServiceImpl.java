package cl.capebe.asignaciones_service.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.capebe.asignaciones_service.entities.Asignacion;
import cl.capebe.asignaciones_service.repository.AsignacionRepository;

@Service
public class AsignacionServiceImpl implements AsignacionService {

    private final AsignacionRepository repo;

    public AsignacionServiceImpl(AsignacionRepository repo) {
        this.repo = repo;
    }

    @Override
    public List<Asignacion> obtenerTodos() {
        return repo.findAll();
    }

    @Override
    public Optional<Asignacion> obtenerPorId(Long id) {
        return repo.findById(id);
    }

    @Override
    public Asignacion crear(Asignacion asignacion) {

        // Comprobar que los ID sean validos.
        if (asignacion.getPasajeroId() == null ||
                asignacion.getVueloId() == null ||
                asignacion.getPasajeroId() <= 0 ||
                asignacion.getVueloId() <= 0) {

            throw new IllegalArgumentException(
                    "Debe seleccionar pasajero y vuelo");
        }

        // Revisar si el pasajero ya tiene una asignacion.
        List<Asignacion> lista = repo.findAll();

        for (Asignacion a : lista) {
            if (a.getPasajeroId().equals(
                    asignacion.getPasajeroId())) {

                throw new IllegalArgumentException(
                        "El pasajero ya tiene un vuelo asignado");
            }
        }

        // Guardar si pasa las validaciones.
        return repo.save(asignacion);
    }

    @Override
    public int eliminarPorPasajero(Long pasajeroId) {

        List<Asignacion> lista = repo.findByPasajeroId(pasajeroId);
        repo.deleteAll(lista);
        return lista.size();
    }
}
