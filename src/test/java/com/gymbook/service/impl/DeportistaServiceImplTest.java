package com.gymbook.service.impl;

import com.gymbook.entity.Deportista;
import com.gymbook.entity.Rutina;
import com.gymbook.repository.DeportistaRepository;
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
class DeportistaServiceImplTest {

    @Mock
    private DeportistaRepository deportistaRepository;

    @Mock
    private RutinaRepository rutinaRepository;

    @InjectMocks
    private DeportistaServiceImpl deportistaService;

    private Deportista deportista;

    @BeforeEach
    void setUp() {
        deportista = new Deportista();
        deportista.setId(1L);
        deportista.setNombre("noPainNoPaella");
        deportista.setEmail("noPainNoPaella@gymbook.com");
        deportista.setNivel("Intermedio");
    }

    @Test
    void deberiaListarTodosLosDeportistas() {
        List<Deportista> deportistas = List.of(deportista);

        when(deportistaRepository.findAll()).thenReturn(deportistas);

        List<Deportista> resultado = deportistaService.findAll();

        assertEquals(1, resultado.size());
        assertEquals("noPainNoPaella", resultado.get(0).getNombre());
        verify(deportistaRepository, times(1)).findAll();
    }

    @Test
    void deberiaEncontrarDeportistaPorId() {
        when(deportistaRepository.findById(1L)).thenReturn(Optional.of(deportista));

        Optional<Deportista> resultado = deportistaService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("noPainNoPaella", resultado.get().getNombre());
        verify(deportistaRepository, times(1)).findById(1L);
    }

    @Test
    void deberiaDevolverOptionalVacioSiNoEncuentraDeportista() {
        when(deportistaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Deportista> resultado = deportistaService.findById(99L);

        assertFalse(resultado.isPresent());
        verify(deportistaRepository, times(1)).findById(99L);
    }

    @Test
    void deberiaCrearDeportista() {
        when(deportistaRepository.save(deportista)).thenReturn(deportista);

        Deportista resultado = deportistaService.create(deportista);

        assertNotNull(resultado);
        assertEquals("noPainNoPaella", resultado.getNombre());
        assertEquals("Intermedio", resultado.getNivel());
        verify(deportistaRepository, times(1)).save(deportista);
    }

    @Test
    void deberiaActualizarDeportistaExistente() {
        Deportista datosActualizados = new Deportista();
        datosActualizados.setNombre("GymBroGranada");
        datosActualizados.setEmail("gymbrogranada@gymbook.com");
        datosActualizados.setNivel("Avanzado");

        when(deportistaRepository.findById(1L)).thenReturn(Optional.of(deportista));
        when(deportistaRepository.save(deportista)).thenReturn(deportista);

        Optional<Deportista> resultado = deportistaService.update(1L, datosActualizados);

        assertTrue(resultado.isPresent());
        assertEquals("GymBroGranada", resultado.get().getNombre());
        assertEquals("gymbrogranada@gymbook.com", resultado.get().getEmail());
        assertEquals("Avanzado", resultado.get().getNivel());

        verify(deportistaRepository, times(1)).findById(1L);
        verify(deportistaRepository, times(1)).save(deportista);
    }

    @Test
    void noDeberiaActualizarDeportistaInexistente() {
        when(deportistaRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Deportista> resultado = deportistaService.update(99L, deportista);

        assertFalse(resultado.isPresent());
        verify(deportistaRepository, times(1)).findById(99L);
        verify(deportistaRepository, never()).save(any(Deportista.class));
    }

    @Test
    void deberiaBorrarDeportistaExistenteYDesasociarSusRutinas() {
        Rutina rutina = new Rutina();
        rutina.setId(1L);
        rutina.setNombre("Base de fuerza 3 días");
        rutina.setObjetivo("Rutina sencilla para volver a entrenar con básicos");
        rutina.setDiasSemana(3);
        rutina.setDeportista(deportista);

        List<Rutina> rutinasDelDeportista = List.of(rutina);

        when(deportistaRepository.findById(1L)).thenReturn(Optional.of(deportista));
        when(rutinaRepository.findByDeportistaId(1L)).thenReturn(rutinasDelDeportista);

        boolean resultado = deportistaService.delete(1L);

        assertTrue(resultado);
        assertNull(rutina.getDeportista());

        verify(deportistaRepository, times(1)).findById(1L);
        verify(rutinaRepository, times(1)).findByDeportistaId(1L);
        verify(rutinaRepository, times(1)).saveAll(rutinasDelDeportista);
        verify(deportistaRepository, times(1)).delete(deportista);
    }

    @Test
    void noDeberiaBorrarDeportistaInexistente() {
        when(deportistaRepository.findById(99L)).thenReturn(Optional.empty());

        boolean resultado = deportistaService.delete(99L);

        assertFalse(resultado);

        verify(deportistaRepository, times(1)).findById(99L);
        verify(rutinaRepository, never()).findByDeportistaId(anyLong());
        verify(rutinaRepository, never()).saveAll(anyList());
        verify(deportistaRepository, never()).delete(any(Deportista.class));
    }
}