package com.gymbook.service.impl;

import com.gymbook.entity.Deportista;
import com.gymbook.entity.Rutina;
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
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RutinaServiceImplTest {

    @Mock
    private RutinaRepository rutinaRepository;

    @InjectMocks
    private RutinaServiceImpl rutinaService;

    private Rutina rutina;
    private Deportista deportista;

    @BeforeEach
    void setUp() {
        deportista = new Deportista();
        deportista.setId(1L);
        deportista.setNombre("noPainNoPaella");
        deportista.setEmail("noPainNoPaella@gymbook.com");
        deportista.setNivel("Intermedio");

        rutina = new Rutina();
        rutina.setId(1L);
        rutina.setNombre("Torso/Pierna 4 días");
        rutina.setObjetivo("Fuerza e hipertrofia");
        rutina.setDiasSemana(4);
        rutina.setDeportista(deportista);
    }

    @Test
    void deberiaListarTodasLasRutinas() {
        List<Rutina> rutinas = List.of(rutina);

        when(rutinaRepository.findAll()).thenReturn(rutinas);

        List<Rutina> resultado = rutinaService.findAll();

        assertEquals(1, resultado.size());
        assertEquals("Torso/Pierna 4 días", resultado.get(0).getNombre());
        verify(rutinaRepository, times(1)).findAll();
    }

    @Test
    void deberiaEncontrarRutinaPorId() {
        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));

        Optional<Rutina> resultado = rutinaService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Torso/Pierna 4 días", resultado.get().getNombre());
        verify(rutinaRepository, times(1)).findById(1L);
    }

    @Test
    void deberiaDevolverOptionalVacioSiNoEncuentraRutina() {
        when(rutinaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Rutina> resultado = rutinaService.findById(99L);

        assertFalse(resultado.isPresent());
        verify(rutinaRepository, times(1)).findById(99L);
    }

    @Test
    void deberiaCrearRutina() {
        when(rutinaRepository.save(rutina)).thenReturn(rutina);

        Rutina resultado = rutinaService.create(rutina);

        assertNotNull(resultado);
        assertEquals("Torso/Pierna 4 días", resultado.getNombre());
        assertEquals("Fuerza e hipertrofia", resultado.getObjetivo());
        assertEquals(4, resultado.getDiasSemana());
        assertEquals(deportista, resultado.getDeportista());
        verify(rutinaRepository, times(1)).save(rutina);
    }

    @Test
    void deberiaActualizarRutinaExistente() {
        Deportista nuevoDeportista = new Deportista();
        nuevoDeportista.setId(2L);
        nuevoDeportista.setNombre("PowerBuilder");
        nuevoDeportista.setEmail("powerbuilder@gymbook.com");
        nuevoDeportista.setNivel("Avanzado");

        Rutina datosActualizados = new Rutina();
        datosActualizados.setNombre("Fullbody 3 días");
        datosActualizados.setObjetivo("Acondicionamiento general");
        datosActualizados.setDeportista(nuevoDeportista);

        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));
        when(rutinaRepository.save(rutina)).thenReturn(rutina);

        Optional<Rutina> resultado = rutinaService.update(1L, datosActualizados);

        assertTrue(resultado.isPresent());
        assertEquals("Fullbody 3 días", resultado.get().getNombre());
        assertEquals("Acondicionamiento general", resultado.get().getObjetivo());
        assertEquals(nuevoDeportista, resultado.get().getDeportista());

        verify(rutinaRepository, times(1)).findById(1L);
        verify(rutinaRepository, times(1)).save(rutina);
    }

    @Test
    void noDeberiaActualizarRutinaInexistente() {
        when(rutinaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Rutina> resultado = rutinaService.update(99L, rutina);

        assertFalse(resultado.isPresent());
        verify(rutinaRepository, times(1)).findById(99L);
        verify(rutinaRepository, never()).save(any(Rutina.class));
    }

    @Test
    void deberiaBorrarRutinaExistente() {
        when(rutinaRepository.findById(1L)).thenReturn(Optional.of(rutina));

        boolean resultado = rutinaService.delete(1L);

        assertTrue(resultado);
        verify(rutinaRepository, times(1)).findById(1L);
        verify(rutinaRepository, times(1)).delete(rutina);
    }

    @Test
    void noDeberiaBorrarRutinaInexistente() {
        when(rutinaRepository.findById(99L)).thenReturn(Optional.empty());

        boolean resultado = rutinaService.delete(99L);

        assertFalse(resultado);
        verify(rutinaRepository, times(1)).findById(99L);
        verify(rutinaRepository, never()).delete(any(Rutina.class));
    }
}