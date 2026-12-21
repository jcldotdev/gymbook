package com.gymbook.controller;

import com.gymbook.entity.DiaRutina;
import com.gymbook.entity.Rutina;
import com.gymbook.repository.DiaRutinaRepository;
import com.gymbook.repository.RutinaRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.context.WebApplicationContext;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest
@Transactional
class DiaRutinaControllerTest {

    private static final String URL = "/api/v1/dias-rutina";

    @Autowired
    private RutinaRepository rutinas;
    @Autowired
    private DiaRutinaRepository dias;
    private MockMvc mvc;

    @BeforeEach
    void setUp(@Autowired WebApplicationContext context) {
        mvc = MockMvcBuilders.webAppContextSetup(context).build();
    }

    @Test
    void filtraPorRutinaYOrdenaPorPosicion() throws Exception {
        Rutina rutina = rutinas.save(new Rutina());
        guardarDia(rutina, 2);
        guardarDia(rutinas.save(new Rutina()), 1);
        guardarDia(rutina, 1);

        mvc.perform(get(URL).param("rutinaId", rutina.getId().toString()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].ordenDia").value(1))
                .andExpect(jsonPath("$[1].ordenDia").value(2))
                .andExpect(jsonPath("$[0].rutina.id").value(rutina.getId()))
                .andExpect(jsonPath("$[1].rutina.id").value(rutina.getId()));
    }

    @Test
    void devuelveListaVaciaParaRutinaSinDias() throws Exception {
        Rutina rutina = rutinas.save(new Rutina());
        mvc.perform(get(URL).param("rutinaId", rutina.getId().toString()))
                .andExpect(status().isOk())
                .andExpect(content().json("[]"));
    }

    @Test
    void conservaElListadoCompletoSinFiltro() throws Exception {
        guardarDia(rutinas.save(new Rutina()), 1);
        mvc.perform(get(URL))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(dias.count()));
    }

    private void guardarDia(Rutina rutina, int posicion) {
        DiaRutina dia = new DiaRutina();
        dia.setRutina(rutina);
        dia.setOrdenDia(posicion);
        dias.save(dia);
    }
}
