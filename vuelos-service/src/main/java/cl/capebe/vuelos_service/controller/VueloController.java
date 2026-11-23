package cl.capebe.vuelos_service.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import cl.capebe.vuelos_service.entities.Vuelo;
import cl.capebe.vuelos_service.services.VueloService;

@RestController
@RequestMapping("/api/vuelos")
public class VueloController {

    private final VueloService vueloService;

    public VueloController(VueloService vueloService) {
        this.vueloService = vueloService;
    }

    @GetMapping
    public List<Vuelo> listarVuelos() {
        return vueloService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vuelo> obtenerVuelo(
            @PathVariable Long id) {

        return vueloService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> crearVuelo(
            @RequestBody Vuelo vuelo) {

        try {
            Vuelo nuevoVuelo = vueloService.crear(vuelo);

            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(nuevoVuelo);

        } catch (IllegalArgumentException e) {

            return ResponseEntity
                    .badRequest()
                    .body(e.getMessage());
        }
    }
}
