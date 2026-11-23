
package cl.capebe.vuelos_service.services;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

import cl.capebe.vuelos_service.entities.Vuelo;
import cl.capebe.vuelos_service.repository.VueloRepository;

class VueloServiceImplTest {

    //debeCalcularHorasConsumidas
    @Test
    void testHoras() {

        // Creamos un repositorio falso para probar sin PostgreSQL.
        VueloRepository repo = mock(VueloRepository.class);
        VueloServiceImpl serv = new VueloServiceImpl(repo);

        Vuelo vuelo = crearVuelo();

        // Simulamos que el repositorio guarda el vuelo.
        when(repo.save(vuelo)).thenReturn(vuelo);

        Vuelo res = serv.crear(vuelo);

        // Verificamos que 120.3 - 120.2 sea 0.1 horas.
        assertEquals(0.1, res.getHorasVueloConsumidas(), 0.0001);

        // Comprobamos que se haya llamado a save().
        verify(repo).save(vuelo);
    }

    //debeRechazarHorometroIncorrecto(
    @Test
    void testHorometro() {

        VueloRepository repo = mock(VueloRepository.class);
        VueloServiceImpl serv = new VueloServiceImpl(repo);

        Vuelo vuelo = crearVuelo();

        // Dejamos el horometro final menor al inicial.
        vuelo.setHorometroFinal(120.1);

        // La funcion debe rechazar los datos incorrectos.
        assertThrows(
                IllegalArgumentException.class,
                () -> serv.crear(vuelo)
        );
    }

    //debeRechazarTripulantesInvalidos()
    @Test
    void testTripulantes() {

        VueloRepository repo = mock(VueloRepository.class);
        VueloServiceImpl serv = new VueloServiceImpl(repo);

        Vuelo vuelo = crearVuelo();

        // Colocamos una cantidad incorrecta.
        vuelo.setTripulantes(0);

        // Esperamos que el servicio rechace el registro.
        assertThrows(
                IllegalArgumentException.class,
                () -> serv.crear(vuelo)
        );
    }

    //crearVueloDePrueba()
    private Vuelo crearVuelo() {

        Vuelo vuelo = new Vuelo();

        vuelo.setMatricula("CC-ABC");
        vuelo.setModelo("Cessna 172");
        vuelo.setPiloto("Piloto de Prueba");
        vuelo.setTripulantes(2);
        vuelo.setHorometroInicial(120.2);
        vuelo.setHorometroFinal(120.3);

        return vuelo;
    }
}
