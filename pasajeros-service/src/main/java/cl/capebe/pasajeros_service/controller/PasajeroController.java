package cl.capebe.pasajeros_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import cl.capebe.pasajeros_service.entities.Pasajero;
import cl.capebe.pasajeros_service.services.PasajeroService;

@RestController
@RequestMapping("/api/pasajeros")
public class PasajeroController {

    private final PasajeroService pasajeroService;

    public PasajeroController(PasajeroService pasajeroService) {
        this.pasajeroService = pasajeroService;
    }

    @GetMapping
    public List<Pasajero> listarPasajeros() {
        return pasajeroService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Pasajero> obtenerPasajero(
            @PathVariable Long id) {

        return pasajeroService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Pasajero crearPasajero(
            @RequestBody Pasajero pasajero) {

        return pasajeroService.crear(pasajero);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Pasajero> actualizarPasajero(
            @PathVariable Long id,
            @RequestBody Pasajero pasajero) {

        return pasajeroService.actualizar(id, pasajero)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarPasajero(
            @PathVariable Long id) {

        if (pasajeroService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}
