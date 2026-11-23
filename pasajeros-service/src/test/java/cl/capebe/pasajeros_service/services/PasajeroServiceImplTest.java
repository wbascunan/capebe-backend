package cl.capebe.pasajeros_service.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;

import cl.capebe.pasajeros_service.entities.Pasajero;
import cl.capebe.pasajeros_service.repository.PasajeroRepository;

class PasajeroServiceImplTest {

    @Test
    void debeCrearPasajero() {

        PasajeroRepository repository =
                mock(PasajeroRepository.class);

        PasajeroServiceImpl service =
                new PasajeroServiceImpl(repository);

        Pasajero pasajero = new Pasajero();
        pasajero.setNombreCompleto("Pasajero de Prueba");

        when(repository.save(pasajero))
                .thenReturn(pasajero);

        Pasajero resultado = service.crear(pasajero);

        assertEquals(
                "Pasajero de Prueba",
                resultado.getNombreCompleto()
        );

        verify(repository).save(pasajero);
    }

    @Test
    void debeObtenerTodosLosPasajeros() {

        PasajeroRepository repository =
                mock(PasajeroRepository.class);

        PasajeroServiceImpl service =
                new PasajeroServiceImpl(repository);

        Pasajero pasajero = new Pasajero();

        when(repository.findAll())
                .thenReturn(List.of(pasajero));

        List<Pasajero> resultado =
                service.obtenerTodos();

        assertEquals(1, resultado.size());
    }

    @Test
    void debeRetornarVacioSiNoExistePasajero() {

        PasajeroRepository repository =
                mock(PasajeroRepository.class);

        PasajeroServiceImpl service =
                new PasajeroServiceImpl(repository);

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        Optional<Pasajero> resultado =
                service.obtenerPorId(99L);

        assertTrue(resultado.isEmpty());
    }
}
