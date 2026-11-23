package cl.capebe.vuelos_service.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "vuelos")
public class Vuelo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String matricula;
    private String modelo;
    private String piloto;
    private Integer tripulantes;

    private Double horometroInicial;
    private Double horometroFinal;
    private Double horasVueloConsumidas;

    public Vuelo() {
    }
}
