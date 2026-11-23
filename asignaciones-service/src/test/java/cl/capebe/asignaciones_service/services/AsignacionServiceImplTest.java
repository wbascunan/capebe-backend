package cl.capebe.asignaciones_service.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;

import cl.capebe.asignaciones_service.entities.Asignacion;
import cl.capebe.asignaciones_service.repository.AsignacionRepository;

class AsignacionServiceImplTest {

    // Comprueba que una asignacion se guarde.
    @Test
    void testCrear() {

        AsignacionRepository repo = mock(AsignacionRepository.class);
        AsignacionServiceImpl serv = new AsignacionServiceImpl(repo);

        Asignacion a = crearAsignacion();

        when(repo.findAll()).thenReturn(List.of());
        when(repo.save(a)).thenReturn(a);

        Asignacion res = serv.crear(a);

        assertEquals(1L, res.getPasajeroId());
        verify(repo).save(a);
    }

    // Comprueba que un pasajero no se asigne dos veces.
    @Test
    void testDuplicado() {

        AsignacionRepository repo = mock(AsignacionRepository.class);
        AsignacionServiceImpl serv = new AsignacionServiceImpl(repo);

        Asignacion a = crearAsignacion();
        when(repo.findAll()).thenReturn(List.of(a));

        assertThrows(
                IllegalArgumentException.class,
                () -> serv.crear(crearAsignacion())
        );

        verify(repo, never()).save(any(Asignacion.class));
    }

    // Comprueba que no se acepten ID incorrectos.
    @Test
    void testIds() {

        AsignacionRepository repo = mock(AsignacionRepository.class);
        AsignacionServiceImpl serv = new AsignacionServiceImpl(repo);

        Asignacion a = crearAsignacion();
        a.setPasajeroId(0L);

        assertThrows(
                IllegalArgumentException.class,
                () -> serv.crear(a)
        );

        verify(repo, never()).save(any(Asignacion.class));
    }

    // Crea datos para reutilizar en las pruebas.
    private Asignacion crearAsignacion() {

        Asignacion a = new Asignacion();

        a.setPasajeroId(1L);
        a.setVueloId(1L);

        return a;
    }
}
