package cl.capebe.pasajeros_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.capebe.pasajeros_service.entities.Pasajero;

public interface PasajeroRepository
        extends JpaRepository<Pasajero, Long> {

}
