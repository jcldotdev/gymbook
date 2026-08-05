package com.gymbook.service.impl;

import com.gymbook.entity.DiaRutina;
import com.gymbook.entity.Ejercicio;
import com.gymbook.entity.Rutina;
import com.gymbook.repository.DiaRutinaRepository;
import com.gymbook.repository.EjercicioRepository;
import com.gymbook.repository.RutinaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DiaRutinaServiceImplTest {

    @Mock
    private DiaRutinaRepository diaRutinaRepository;

    @Mock
    private EjercicioRepository ejercicioRepository;

    @Mock
    private RutinaRepository rutinaRepository;

    @InjectMocks
    private DiaRutinaServiceImpl diaRutinaService;

    private Rutina rutina;
    private DiaRutina diaRutina;
    private DiaRutina segundoDia;
    private Ejercicio pressBanca;
    private Ejercicio remo;

    @BeforeEach
    void setUp() {
        rutina = new Rutina();
        rutina.setId(1L);
        rutina.setNombre("Torso/Pierna 4 días");
        rutina.setObjetivo("Fuerza e hipertrofia");
        rutina.setDiasSemana(0);

        diaRutina = new DiaRutina();
        diaRutina.setId(1L);
        diaRutina.setNombre("Torso A");
        diaRutina.setDescripcion("Día centrado en empujes y tirones.");
        diaRutina.setOrdenDia(1);
        diaRutina.setRutina(rutina);

        segundoDia = new DiaRutina();
        segundoDia.setId(2L);
        segundoDia.setNombre("Pierna A");
        segundoDia.setDescripcion("Día centrado en sentadilla y cadena posterior.");
        segundoDia.setOrdenDia(2);
        segundoDia.setRutina(rutina);

        pressBanca = new Ejercicio();
        pressBanca.setId(1L);
        pressBanca.setNombre("Press banca");
        pressBanca.setDescripcion("Ejercicio básico de empuje horizontal.");
        pressBanca.setTipo("FUERZA");
        pressBanca.setDificultad("Intermedia");

        remo = new Ejercicio();
        remo.setId(2L);
        remo.setNombre("Remo con barra");
        remo.setDescripcion("Ejercicio básico de tracción horizontal.");
        remo.setTipo("FUERZA");
        remo.setDificultad("Intermedia");
    }

    @Test
    void deberiaListarTodosLosDiasRutina() {
        List<DiaRutina> diasRutina = List.of(diaRutina, segundoDia);

        when(diaRutinaRepository.findAll()).thenReturn(diasRutina);

        List<DiaRutina> resultado = diaRutinaService.findAll();

        assertEquals(2, resultado.size());
        assertEquals("Torso A", resultado.get(0).getNombre());
        assertEquals("Pierna A", resultado.get(1).getNombre());
        verify(diaRutinaRepository, times(1)).findAll();
    }

    @Test
    void deberiaEncontrarDiaRutinaPorId() {
        when(diaRutinaRepository.findById(1L)).thenReturn(Optional.of(diaRutina));

        Optional<DiaRutina> resultado = diaRutinaService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Torso A", resultado.get().getNombre());
        verify(diaRutinaRepository, times(1)).findById(1L);
    }

    @Test
    void deberiaDevolverOptionalVacioSiNoEncuentraDiaRutina() {
        when(diaRutinaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<DiaRutina> resultado = diaRutinaService.findById(99L);

        assertFalse(resultado.isPresent());
        verify(diaRutinaRepository, times(1)).findById(99L);
    }

    @Test
    void deberiaCrearDiaRutinaYActualizarDiasSemana() {
        List<DiaRutina> diasDeLaRutina = List.of(diaRutina, segundoDia);

        when(diaRutinaRepository.save(any(DiaRutina.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(diaRutinaRepository.findByRutinaIdOrderByOrdenDiaAsc(1L))
                .thenReturn(diasDeLaRutina);
        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));
        when(rutinaRepository.save(rutina)).thenReturn(rutina);
        when(diaRutinaRepository.findById(1L)).thenReturn(Optional.of(diaRutina));

        DiaRutina resultado = diaRutinaService.create(diaRutina);

        assertNotNull(resultado);
        assertEquals("Torso A", resultado.getNombre());
        assertEquals(1, diaRutina.getOrdenDia());
        assertEquals(2, segundoDia.getOrdenDia());
        assertEquals(2, rutina.getDiasSemana());

        verify(diaRutinaRepository, atLeastOnce()).save(any(DiaRutina.class));
        verify(diaRutinaRepository, times(2)).findByRutinaIdOrderByOrdenDiaAsc(1L);
        verify(rutinaRepository, times(1)).findById(1L);
        verify(rutinaRepository, times(1)).save(rutina);
    }

    @Test
    void deberiaActualizarDiaRutinaExistenteYActualizarDiasSemana() {
        DiaRutina datosActualizados = new DiaRutina();
        datosActualizados.setNombre("Torso B");
        datosActualizados.setDescripcion("Día alternativo de tren superior.");

        List<DiaRutina> diasDeLaRutina = List.of(diaRutina, segundoDia);

        when(diaRutinaRepository.findById(1L)).thenReturn(Optional.of(diaRutina));
        when(diaRutinaRepository.save(diaRutina)).thenReturn(diaRutina);
        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));
        when(diaRutinaRepository.findByRutinaIdOrderByOrdenDiaAsc(1L))
                .thenReturn(diasDeLaRutina);
        when(rutinaRepository.save(rutina)).thenReturn(rutina);

        Optional<DiaRutina> resultado = diaRutinaService.update(1L, datosActualizados);

        assertTrue(resultado.isPresent());
        assertEquals("Torso B", resultado.get().getNombre());
        assertEquals("Día alternativo de tren superior.", resultado.get().getDescripcion());
        assertEquals(2, rutina.getDiasSemana());

        verify(diaRutinaRepository, times(1)).findById(1L);
        verify(diaRutinaRepository, times(1)).save(diaRutina);
        verify(rutinaRepository, times(1)).findById(1L);
        verify(rutinaRepository, times(1)).save(rutina);
    }

    @Test
    void noDeberiaActualizarDiaRutinaInexistente() {
        when(diaRutinaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<DiaRutina> resultado = diaRutinaService.update(99L, diaRutina);

        assertFalse(resultado.isPresent());

        verify(diaRutinaRepository, times(1)).findById(99L);
        verify(diaRutinaRepository, never()).save(any(DiaRutina.class));
        verify(rutinaRepository, never()).findById(anyLong());
        verify(rutinaRepository, never()).save(any(Rutina.class));
    }

    @Test
    void deberiaBorrarDiaRutinaExistenteLimpiarEjerciciosYActualizarDiasSemana() {
        diaRutina.setEjercicios(new java.util.ArrayList<>(List.of(pressBanca, remo)));

        List<DiaRutina> diasRestantes = List.of(segundoDia);

        when(diaRutinaRepository.findById(1L)).thenReturn(Optional.of(diaRutina));
        when(diaRutinaRepository.save(any(DiaRutina.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        when(diaRutinaRepository.findByRutinaIdOrderByOrdenDiaAsc(1L))
                .thenReturn(diasRestantes);
        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));
        when(rutinaRepository.save(rutina)).thenReturn(rutina);

        boolean resultado = diaRutinaService.delete(1L);

        assertTrue(resultado);
        assertTrue(diaRutina.getEjercicios().isEmpty());
        assertEquals(1, segundoDia.getOrdenDia());
        assertEquals(1, rutina.getDiasSemana());

        verify(diaRutinaRepository, times(1)).findById(1L);
        verify(diaRutinaRepository, times(1)).delete(diaRutina);
        verify(diaRutinaRepository, times(2)).findByRutinaIdOrderByOrdenDiaAsc(1L);
        verify(rutinaRepository, times(1)).findById(1L);
        verify(rutinaRepository, times(1)).save(rutina);
    }

    @Test
    void noDeberiaBorrarDiaRutinaInexistente() {
        when(diaRutinaRepository.findById(99L)).thenReturn(Optional.empty());

        boolean resultado = diaRutinaService.delete(99L);

        assertFalse(resultado);

        verify(diaRutinaRepository, times(1)).findById(99L);
        verify(diaRutinaRepository, never()).delete(any(DiaRutina.class));
        verify(diaRutinaRepository, never()).save(any(DiaRutina.class));
        verify(rutinaRepository, never()).findById(anyLong());
    }

    @Test
    void deberiaAsignarEjerciciosADiaRutina() {
        List<Long> ids = List.of(1L, 2L);
        List<Ejercicio> ejercicios = List.of(pressBanca, remo);

        when(diaRutinaRepository.findById(1L)).thenReturn(Optional.of(diaRutina));
        when(ejercicioRepository.findAllById(ids)).thenReturn(ejercicios);
        when(diaRutinaRepository.save(diaRutina)).thenReturn(diaRutina);

        Optional<DiaRutina> resultado = diaRutinaService.asignarEjercicios(1L, ids);

        assertTrue(resultado.isPresent());
        assertEquals(2, resultado.get().getEjercicios().size());
        assertEquals("Press banca", resultado.get().getEjercicios().get(0).getNombre());
        assertEquals("Remo con barra", resultado.get().getEjercicios().get(1).getNombre());

        verify(diaRutinaRepository, times(1)).findById(1L);
        verify(ejercicioRepository, times(1)).findAllById(ids);
        verify(diaRutinaRepository, times(1)).save(diaRutina);
    }

    @Test
    void noDeberiaAsignarEjerciciosSiDiaRutinaNoExiste() {
        List<Long> ids = List.of(1L, 2L);

        when(diaRutinaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<DiaRutina> resultado = diaRutinaService.asignarEjercicios(99L, ids);

        assertFalse(resultado.isPresent());

        verify(diaRutinaRepository, times(1)).findById(99L);
        verify(ejercicioRepository, never()).findAllById(anyList());
        verify(diaRutinaRepository, never()).save(any(DiaRutina.class));
    }
}