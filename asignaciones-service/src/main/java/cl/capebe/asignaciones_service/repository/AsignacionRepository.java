package cl.capebe.asignaciones_service.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import cl.capebe.asignaciones_service.entities.Asignacion;

public interface AsignacionRepository
        extends JpaRepository<Asignacion, Long> {

    List<Asignacion> findByPasajeroId(Long pasajeroId);
}
