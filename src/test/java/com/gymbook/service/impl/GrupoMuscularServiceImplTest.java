package com.gymbook.service.impl;

import com.gymbook.entity.GrupoMuscular;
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
class GrupoMuscularServiceImplTest {

    @Mock
    private GrupoMuscularRepository grupoMuscularRepository;

    @InjectMocks
    private GrupoMuscularServiceImpl grupoMuscularService;

    private GrupoMuscular grupoMuscular;

    @BeforeEach
    void setUp() {
        grupoMuscular = new GrupoMuscular();
        grupoMuscular.setId(1L);
        grupoMuscular.setNombre("Pecho");
        grupoMuscular.setDescripcion("Grupo muscular principal en ejercicios de empuje horizontal.");
    }

    @Test
    void deberiaListarTodosLosGruposMusculares() {
        List<GrupoMuscular> gruposMusculares = List.of(grupoMuscular);

        when(grupoMuscularRepository.findAll()).thenReturn(gruposMusculares);

        List<GrupoMuscular> resultado = grupoMuscularService.findAll();

        assertEquals(1, resultado.size());
        assertEquals("Pecho", resultado.get(0).getNombre());
        verify(grupoMuscularRepository, times(1)).findAll();
    }

    @Test
    void deberiaEncontrarGrupoMuscularPorId() {
        when(grupoMuscularRepository.findById(1L)).thenReturn(Optional.of(grupoMuscular));

        Optional<GrupoMuscular> resultado = grupoMuscularService.findById(1L);

        assertTrue(resultado.isPresent());
        assertEquals("Pecho", resultado.get().getNombre());
        verify(grupoMuscularRepository, times(1)).findById(1L);
    }

    @Test
    void deberiaDevolverOptionalVacioSiNoEncuentraGrupoMuscular() {
        when(grupoMuscularRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<GrupoMuscular> resultado = grupoMuscularService.findById(99L);

        assertFalse(resultado.isPresent());
        verify(grupoMuscularRepository, times(1)).findById(99L);
    }

    @Test
    void deberiaCrearGrupoMuscular() {
        when(grupoMuscularRepository.save(grupoMuscular)).thenReturn(grupoMuscular);

        GrupoMuscular resultado = grupoMuscularService.create(grupoMuscular);

        assertNotNull(resultado);
        assertEquals("Pecho", resultado.getNombre());
        verify(grupoMuscularRepository, times(1)).save(grupoMuscular);
    }

    @Test
    void deberiaActualizarGrupoMuscularExistente() {
        GrupoMuscular datosActualizados = new GrupoMuscular();
        datosActualizados.setNombre("Espalda");
        datosActualizados.setDescripcion("Grupo muscular principal en ejercicios de tracción.");

        when(grupoMuscularRepository.findById(1L)).thenReturn(Optional.of(grupoMuscular));
        when(grupoMuscularRepository.save(grupoMuscular)).thenReturn(grupoMuscular);

        Optional<GrupoMuscular> resultado = grupoMuscularService.update(1L, datosActualizados);

        assertTrue(resultado.isPresent());
        assertEquals("Espalda", resultado.get().getNombre());
        assertEquals("Grupo muscular principal en ejercicios de tracción.", resultado.get().getDescripcion());
        verify(grupoMuscularRepository, times(1)).findById(1L);
        verify(grupoMuscularRepository, times(1)).save(grupoMuscular);
    }

    @Test
    void noDeberiaActualizarGrupoMuscularInexistente() {
        when(grupoMuscularRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<GrupoMuscular> resultado = grupoMuscularService.update(99L, grupoMuscular);

        assertFalse(resultado.isPresent());
        verify(grupoMuscularRepository, times(1)).findById(99L);
        verify(grupoMuscularRepository, never()).save(any(GrupoMuscular.class));
    }

    @Test
    void deberiaBorrarGrupoMuscularExistente() {
        when(grupoMuscularRepository.findById(1L)).thenReturn(Optional.of(grupoMuscular));

        boolean resultado = grupoMuscularService.delete(1L);

        assertTrue(resultado);
        verify(grupoMuscularRepository, times(1)).findById(1L);
        verify(grupoMuscularRepository, times(1)).delete(grupoMuscular);
    }

    @Test
    void noDeberiaBorrarGrupoMuscularInexistente() {
        when(grupoMuscularRepository.findById(99L)).thenReturn(Optional.empty());

        boolean resultado = grupoMuscularService.delete(99L);

        assertFalse(resultado);
        verify(grupoMuscularRepository, times(1)).findById(99L);
        verify(grupoMuscularRepository, never()).delete(any(GrupoMuscular.class));
    }
}