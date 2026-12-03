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

    @Test
    void debeActualizarPasajeroSinPerderLaFirma() {

        PasajeroRepository repository =
                mock(PasajeroRepository.class);

        PasajeroServiceImpl service =
                new PasajeroServiceImpl(repository);

        Pasajero existente = new Pasajero();
        existente.setId(1L);
        existente.setNombreCompleto("Antes");
        existente.setEstadoConsentimiento("Firmado");
        existente.setFirma("F1:AAAA");

        Pasajero datos = new Pasajero();
        datos.setNombreCompleto("Despues");
        datos.setCedulaIdentidad("1-9");
        datos.setCategoria("Socio Club");
        datos.setPeso(70.0);
        datos.setEstadoConsentimiento(null);
        datos.setFirma("");

        when(repository.findById(1L)).thenReturn(Optional.of(existente));
        when(repository.save(existente)).thenReturn(existente);

        Pasajero resultado = service.actualizar(1L, datos).orElseThrow();

        assertEquals("Despues", resultado.getNombreCompleto());
        assertEquals("Firmado", resultado.getEstadoConsentimiento());
        assertEquals("F1:AAAA", resultado.getFirma());
    }

    @Test
    void actualizarPasajeroInexistenteDevuelveVacio() {

        PasajeroRepository repository =
                mock(PasajeroRepository.class);

        PasajeroServiceImpl service =
                new PasajeroServiceImpl(repository);

        when(repository.findById(9L)).thenReturn(Optional.empty());

        assertTrue(service.actualizar(9L, new Pasajero()).isEmpty());
    }

    @Test
    void debeEliminarPasajero() {

        PasajeroRepository repository =
                mock(PasajeroRepository.class);

        PasajeroServiceImpl service =
                new PasajeroServiceImpl(repository);

        when(repository.existsById(1L)).thenReturn(true);
        when(repository.existsById(2L)).thenReturn(false);

        assertTrue(service.eliminar(1L));
        assertFalse(service.eliminar(2L));

        verify(repository).deleteById(1L);
        verify(repository, never()).deleteById(2L);
    }
}
