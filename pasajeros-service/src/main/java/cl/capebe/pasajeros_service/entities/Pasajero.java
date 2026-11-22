package cl.capebe.pasajeros_service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "pasajeros")
public class Pasajero {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cedulaIdentidad;
    private String nombreCompleto;
    private String categoria;
    private Double peso;

    private String estadoConsentimiento = "Pendiente";
    private String firma = "";

    public Pasajero() {
    }
}