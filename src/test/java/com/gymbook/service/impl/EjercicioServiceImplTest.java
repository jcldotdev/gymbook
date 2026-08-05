package com.gymbook.service.impl;

import com.gymbook.entity.Ejercicio;
import com.gymbook.entity.GrupoMuscular;
import com.gymbook.repository.EjercicioRepository;
import com.gymbook.repository.GrupoMuscularRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EjercicioServiceImplTest {

    @Mock
    private EjercicioRepository ejercicioRepository;

    @Mock
    private GrupoMuscularRepository grupoMuscularRepository;

    @InjectMocks
    private EjercicioServiceImpl ejercicioService;

    private Ejercicio ejercicio;
    private GrupoMuscular pecho;
    private GrupoMuscular triceps;

    @BeforeEach
    void setUp() {
        ejercicio = new Ejercicio();
        ejercicio.setId(1L);
        ejercicio.setNombre("Press banca");
        ejercicio.setDescripcion("Ejercicio básico de empuje horizontal.");
        ejercicio.setTipo("FUERZA");
        ejercicio.setDificultad("Intermedia");

        pecho = new GrupoMuscular();
        pecho.setId(1L);
        pecho.setNombre("Pecho");
        pecho.setDescripcion("Grupo muscular principal en ejercicios de empuje.");

        triceps = new GrupoMuscular();
        triceps.setId(2L);
        triceps.setNombre("Tríceps");
        triceps.setDescripcion("Grupo muscular auxiliar en ejercicios de empuje.");
    }

    @Test
    void deberiaListarTodosLosEjercicios() {
        List<Ejercicio> ejercicios = List.of(ejercicio);

        when(ejercicioRepository.findAll()).thenReturn(ejercicios);

        List<Ejercicio> resultado = ejercicioService.findAll();

        assertEquals(1, resultado.size());
        assertEquals("Press banca", resultado.get(0).getNombre());
        verify(ejercicioRepository, times(1)).findAll();
    }

    @Test
    void deberiaEncontrarEjercicioPorId() {
        when(ejercicioRepository.findById(1L)).thenReturn(Optional.of(ejercicio));

        Optional<Ejercicio> resultado = ejercicioService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Press banca", resultado.get().getNombre());
        verify(ejercicioRepository, times(1)).findById(1L);
    }

    @Test
    void deberiaDevolverOptionalVacioSiNoEncuentraEjercicio() {
        when(ejercicioRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Ejercicio> resultado = ejercicioService.findById(99L);

        assertFalse(resultado.isPresent());
        verify(ejercicioRepository, times(1)).findById(99L);
    }

    @Test
    void deberiaCrearEjercicio() {
        when(ejercicioRepository.save(ejercicio)).thenReturn(ejercicio);

        Ejercicio resultado = ejercicioService.create(ejercicio);

        assertNotNull(resultado);
        assertEquals("Press banca", resultado.getNombre());
        assertEquals("FUERZA", resultado.getTipo());
        assertEquals("Intermedia", resultado.getDificultad());
        verify(ejercicioRepository, times(1)).save(ejercicio);
    }

    @Test
    void deberiaActualizarEjercicioExistente() {
        Ejercicio datosActualizados = new Ejercicio();
        datosActualizados.setNombre("Press inclinado");
        datosActualizados.setDescripcion("Ejercicio de empuje con énfasis en pecho superior.");
        datosActualizados.setTipo("FUERZA");
        datosActualizados.setDificultad("Avanzada");

        when(ejercicioRepository.findById(1L)).thenReturn(Optional.of(ejercicio));
        when(ejercicioRepository.save(ejercicio)).thenReturn(ejercicio);

        Optional<Ejercicio> resultado = ejercicioService.update(1L, datosActualizados);

        assertTrue(resultado.isPresent());
        assertEquals("Press inclinado", resultado.get().getNombre());
        assertEquals("Ejercicio de empuje con énfasis en pecho superior.", resultado.get().getDescripcion());
        assertEquals("FUERZA", resultado.get().getTipo());
        assertEquals("Avanzada", resultado.get().getDificultad());

        verify(ejercicioRepository, times(1)).findById(1L);
        verify(ejercicioRepository, times(1)).save(ejercicio);
    }

    @Test
    void noDeberiaActualizarEjercicioInexistente() {
        when(ejercicioRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Ejercicio> resultado = ejercicioService.update(99L, ejercicio);

        assertFalse(resultado.isPresent());
        verify(ejercicioRepository, times(1)).findById(99L);
        verify(ejercicioRepository, never()).save(any(Ejercicio.class));
    }

    @Test
    void deberiaBorrarEjercicioExistente() {
        when(ejercicioRepository.findById(1L)).thenReturn(Optional.of(ejercicio));

        boolean resultado = ejercicioService.delete(1L);

        assertTrue(resultado);
        verify(ejercicioRepository, times(1)).findById(1L);
        verify(ejercicioRepository, times(1)).delete(ejercicio);
    }

    @Test
    void noDeberiaBorrarEjercicioInexistente() {
        when(ejercicioRepository.findById(99L)).thenReturn(Optional.empty());

        boolean resultado = ejercicioService.delete(99L);

        assertFalse(resultado);
        verify(ejercicioRepository, times(1)).findById(99L);
        verify(ejercicioRepository, never()).delete(any(Ejercicio.class));
    }

    @Test
    void deberiaAsignarGruposMuscularesAEjercicio() {
        List<Long> ids = List.of(1L, 2L);
        List<GrupoMuscular> gruposMusculares = List.of(pecho, triceps);

        when(ejercicioRepository.findById(1L)).thenReturn(Optional.of(ejercicio));
        when(grupoMuscularRepository.findAllById(ids)).thenReturn(gruposMusculares);
        when(ejercicioRepository.save(ejercicio)).thenReturn(ejercicio);

        Optional<Ejercicio> resultado = ejercicioService.asignarGruposMusculares(1L, ids);

        assertTrue(resultado.isPresent());
        assertEquals(2, resultado.get().getGruposMusculares().size());
        assertEquals("Pecho", resultado.get().getGruposMusculares().get(0).getNombre());
        assertEquals("Tríceps", resultado.get().getGruposMusculares().get(1).getNombre());

        verify(ejercicioRepository, times(1)).findById(1L);
        verify(grupoMuscularRepository, times(1)).findAllById(ids);
        verify(ejercicioRepository, times(1)).save(ejercicio);
    }

    @Test
    void noDeberiaAsignarGruposMuscularesSiEjercicioNoExiste() {
        List<Long> ids = List.of(1L, 2L);

        when(ejercicioRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Ejercicio> resultado = ejercicioService.asignarGruposMusculares(99L, ids);

        assertFalse(resultado.isPresent());

        verify(ejercicioRepository, times(1)).findById(99L);
        verify(grupoMuscularRepository, never()).findAllById(anyList());
        verify(ejercicioRepository, never()).save(any(Ejercicio.class));
    }
}