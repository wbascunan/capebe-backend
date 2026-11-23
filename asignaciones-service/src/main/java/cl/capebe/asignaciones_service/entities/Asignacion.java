package cl.capebe.asignaciones_service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "asignaciones")
public class Asignacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // ID del pasajero registrado en Pasajeros.
    private Long pasajeroId;

    // ID del vuelo registrado en Vuelos.
    private Long vueloId;

    public Asignacion() {
    }
}
