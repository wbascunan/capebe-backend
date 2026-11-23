package cl.capebe.vuelos_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.capebe.vuelos_service.entities.Vuelo;

public interface VueloRepository
        extends JpaRepository<Vuelo, Long> {

}
