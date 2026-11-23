package cl.capebe.vuelos_service.services;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import cl.capebe.vuelos_service.entities.Vuelo;
import cl.capebe.vuelos_service.repository.VueloRepository;

@Service
public class VueloServiceImpl implements VueloService {

    private final VueloRepository vueloRepo;

    public VueloServiceImpl(VueloRepository vueloRepository) {
        this.vueloRepo = vueloRepository;
    }

    @Override
    public List<Vuelo> obtenerTodos() {
        return vueloRepo.findAll();
    }

    @Override
    public Optional<Vuelo> obtenerPorId(Long id) {
        return vueloRepo.findById(id);
    }

    @Override
    public Vuelo crear(Vuelo vuelo) {

        if (vuelo.getMatricula() == null ||
                vuelo.getMatricula().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar la matricula");
        }

        if (vuelo.getModelo() == null ||
                vuelo.getModelo().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el modelo");
        }

        if (vuelo.getPiloto() == null ||
                vuelo.getPiloto().trim().isEmpty()) {
            throw new IllegalArgumentException(
                    "Debe ingresar el piloto");
        }

        if (vuelo.getTripulantes() == null ||
                vuelo.getTripulantes() <= 0) {
            throw new IllegalArgumentException(
                    "La cantidad de tripulantes debe ser mayor a cero");
        }

        if (vuelo.getHorometroInicial() == null ||
                vuelo.getHorometroFinal() == null) {
            throw new IllegalArgumentException(
                    "Debe ingresar ambos horometros");
        }

        double inicial = vuelo.getHorometroInicial();
        double fin = vuelo.getHorometroFinal();

        if (inicial < 0 || fin <= inicial) {
            throw new IllegalArgumentException(
                    "El horometro final debe ser mayor al inicial");
        }

        double horas = Math.round((fin - inicial) * 100.0) / 100.0;

        vuelo.setHorasVueloConsumidas(horas);

        return vueloRepo.save(vuelo);
    }
}
