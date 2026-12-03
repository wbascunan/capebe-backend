package cl.capebe.asignaciones_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.capebe.asignaciones_service.entities.Asignacion;
import cl.capebe.asignaciones_service.services.AsignacionService;

@RestController
@RequestMapping("/api/asignaciones")
public class AsignacionController {

    private final AsignacionService serv;

    public AsignacionController(AsignacionService serv) {
        this.serv = serv;
    }

    @GetMapping
    public List<Asignacion> listar() {
        return serv.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Asignacion> buscar(
            @PathVariable Long id) {

        return serv.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crear(
            @RequestBody Asignacion asignacion) {

        try {
            Asignacion nueva = serv.crear(asignacion);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(nueva);

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }

    // Se usa al eliminar un pasajero, para no dejar asignaciones huerfanas.
    @DeleteMapping("/pasajero/{pasajeroId}")
    public ResponseEntity<Void> eliminarPorPasajero(
            @PathVariable Long pasajeroId) {

        serv.eliminarPorPasajero(pasajeroId);
        return ResponseEntity.noContent().build();
    }
}
