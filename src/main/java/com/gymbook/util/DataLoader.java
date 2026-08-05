package com.gymbook.util;

import com.github.javafaker.Faker;
import com.gymbook.entity.Deportista;
import com.gymbook.entity.DiaRutina;
import com.gymbook.entity.Ejercicio;
import com.gymbook.entity.GrupoMuscular;
import com.gymbook.entity.Rutina;
import com.gymbook.repository.DeportistaRepository;
import com.gymbook.repository.DiaRutinaRepository;
import com.gymbook.repository.EjercicioRepository;
import com.gymbook.repository.GrupoMuscularRepository;
import com.gymbook.repository.RutinaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Locale;
import java.text.Normalizer;

/**
 * Carga datos iniciales en la base de datos al arrancar la aplicación.
 *
 * <p>Esta clase crea grupos musculares, ejercicios, deportistas, rutinas y días
 * de rutina para que GymBook tenga información disponible desde el primer inicio.
 * También utiliza {@link Faker} para generar deportistas adicionales de ejemplo.</p>
 *
 * <p>Los datos principales se crean manualmente para mantener coherencia en la
 * demostración de la aplicación. Los deportistas generados con Faker representan
 * usuarios casuales dentro del sistema.</p>
 *
 * @author Javier Cabrera Linares
 * @version 2.0
 * @since 1.0
 */
@Component
public class DataLoader implements CommandLineRunner {

        private final DeportistaRepository deportistaRepository;
        private final RutinaRepository rutinaRepository;
        private final DiaRutinaRepository diaRutinaRepository;
        private final EjercicioRepository ejercicioRepository;
        private final GrupoMuscularRepository grupoMuscularRepository;

        private final Faker faker = new Faker(Locale.forLanguageTag("es"));
        /**
         * Crea el cargador de datos con los repositorios necesarios.
         *
         * @param deportistaRepository repositorio de deportistas.
         * @param rutinaRepository repositorio de rutinas.
         * @param diaRutinaRepository repositorio de días de rutina.
         * @param ejercicioRepository repositorio de ejercicios.
         * @param grupoMuscularRepository repositorio de grupos musculares.
         */

        public DataLoader(DeportistaRepository deportistaRepository,
                        RutinaRepository rutinaRepository,
                        DiaRutinaRepository diaRutinaRepository,
                        EjercicioRepository ejercicioRepository,
                        GrupoMuscularRepository grupoMuscularRepository) {
                this.deportistaRepository = deportistaRepository;
                this.rutinaRepository = rutinaRepository;
                this.diaRutinaRepository = diaRutinaRepository;
                this.ejercicioRepository = ejercicioRepository;
                this.grupoMuscularRepository = grupoMuscularRepository;
        }
        /**
         * Ejecuta la carga inicial de datos al arrancar Spring Boot.
         *
         * <p>La carga solo se realiza si no hay deportistas ni rutinas en la base
         * de datos. Así se evita duplicar registros en caso de reinicio.</p>
         *
         * @param args argumentos recibidos al iniciar la aplicación.
         */

        @Override
        public void run(String... args) {
                if (deportistaRepository.count() == 0 && rutinaRepository.count() == 0) {
                cargarDatosIniciales();
                }
        }
        /**
         * Crea los datos iniciales principales de GymBook.
         *
         * <p>El orden de creación es importante: primero se crean grupos musculares,
         * después ejercicios, deportistas, rutinas y finalmente días de rutina con
         * sus ejercicios asociados.</p>
         */

        private void cargarDatosIniciales() {
        GrupoMuscular pecho = crearGrupoMuscular(
                "Pecho",
                "Grupo muscular principal en ejercicios de empuje horizontal."
        );

        GrupoMuscular espalda = crearGrupoMuscular(
                "Espalda",
                "Grupo muscular principal en ejercicios de tracción."
        );

        GrupoMuscular pierna = crearGrupoMuscular(
                "Pierna",
                "Categoría general para ejercicios de tren inferior."
        );

        GrupoMuscular gluteo = crearGrupoMuscular(
                "Glúteo",
                "Grupo muscular importante en ejercicios de cadera, sentadilla y peso muerto."
        );

        GrupoMuscular hombro = crearGrupoMuscular(
                "Hombro",
                "Grupo muscular implicado en empuje vertical y estabilidad escapular."
        );

        GrupoMuscular biceps = crearGrupoMuscular(
                "Bíceps",
                "Grupo muscular implicado en tracción y flexión de codo."
        );

        GrupoMuscular triceps = crearGrupoMuscular(
                "Tríceps",
                "Grupo muscular implicado en empuje y extensión de codo."
        );

        GrupoMuscular abdomen = crearGrupoMuscular(
                "Abdomen",
                "Grupo muscular implicado en ejercicios de core y estabilidad."
        );

        GrupoMuscular cardio = crearGrupoMuscular(
                "Cardio",
                "Categoría para ejercicios cardiovasculares."
        );

        Ejercicio pressBanca = crearEjercicio(
                "Press banca",
                "Ejercicio básico de empuje horizontal. Principal: pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Intermedia",
                pecho,
                triceps,
                hombro
        );

        Ejercicio pressInclinado = crearEjercicio(
                "Press inclinado",
                "Ejercicio de empuje inclinado. Principal: pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Intermedia",
                pecho,
                triceps,
                hombro
        );

        Ejercicio fondos = crearEjercicio(
                "Fondos en paralelas",
                "Ejercicio de empuje con peso corporal. Principal: pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Alta",
                pecho,
                triceps,
                hombro
        );

        Ejercicio flexiones = crearEjercicio(
                "Flexiones",
                "Ejercicio básico de empuje con peso corporal. Principal: pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Baja",
                pecho,
                triceps,
                hombro
        );

        Ejercicio pressMancuernas = crearEjercicio(
                "Press con mancuernas",
                "Ejercicio de empuje horizontal con mayor recorrido que la barra. Principal: pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Intermedia",
                pecho,
                triceps,
                hombro
        );

        Ejercicio pressDeclinado = crearEjercicio(
                "Press declinado",
                "Variante de press con énfasis en la zona inferior del pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Intermedia",
                pecho,
                triceps,
                hombro
        );

        Ejercicio aperturasMancuernas = crearEjercicio(
                "Aperturas con mancuernas",
                "Ejercicio de aislamiento para pecho con énfasis en control y recorrido.",
                "Fuerza",
                "Baja",
                pecho
        );

        Ejercicio pecDeck = crearEjercicio(
                "Pec deck",
                "Ejercicio en máquina para aislar el pecho de forma controlada.",
                "Fuerza",
                "Baja",
                pecho
        );

        Ejercicio crucePoleas = crearEjercicio(
                "Cruce de poleas",
                "Ejercicio de aislamiento para pecho que permite mantener tensión durante todo el recorrido.",
                "Fuerza",
                "Intermedia",
                pecho
        );

        Ejercicio pressMaquinaPecho = crearEjercicio(
                "Press máquina de pecho",
                "Ejercicio guiado de empuje horizontal. Principal: pecho. Secundarios: tríceps y hombro.",
                "Fuerza",
                "Baja",
                pecho,
                triceps,
                hombro
        );

        Ejercicio flexionesInclinadas = crearEjercicio(
                "Flexiones inclinadas",
                "Variante sencilla de flexiones apoyando las manos en una superficie elevada. Principal: pecho.",
                "Fuerza",
                "Baja",
                pecho,
                triceps
        );

        Ejercicio pressMilitar = crearEjercicio(
                "Press militar",
                "Ejercicio de empuje vertical. Principal: hombro. Secundario: tríceps.",
                "Fuerza",
                "Intermedia",
                hombro,
                triceps
        );

        Ejercicio elevacionesLaterales = crearEjercicio(
                "Elevaciones laterales",
                "Ejercicio de aislamiento para hombro.",
                "Fuerza",
                "Baja",
                hombro
        );

        Ejercicio facePull = crearEjercicio(
                "Face pull",
                "Ejercicio de control escapular y hombro posterior. Principal: hombro. Secundario: espalda.",
                "Fuerza",
                "Baja",
                hombro,
                espalda
        );

        Ejercicio dominadas = crearEjercicio(
                "Dominadas",
                "Ejercicio de tracción vertical con peso corporal. Principal: espalda. Secundario: bíceps.",
                "Fuerza",
                "Alta",
                espalda,
                biceps
        );

        Ejercicio jalonAlPecho = crearEjercicio(
                "Jalón al pecho",
                "Ejercicio de tracción vertical en polea. Principal: espalda. Secundario: bíceps.",
                "Fuerza",
                "Baja",
                espalda,
                biceps
        );

        Ejercicio remoBarra = crearEjercicio(
                "Remo con barra",
                "Ejercicio de tracción horizontal. Principal: espalda. Secundario: bíceps.",
                "Fuerza",
                "Intermedia",
                espalda,
                biceps
        );

        Ejercicio remoSentado = crearEjercicio(
                "Remo sentado",
                "Ejercicio de tracción horizontal en máquina o polea. Principal: espalda. Secundario: bíceps.",
                "Fuerza",
                "Baja",
                espalda,
                biceps
        );

        Ejercicio remoPechoApoyado = crearEjercicio(
                "Remo con pecho apoyado",
                "Ejercicio de tracción horizontal que reduce la carga lumbar. Principal: espalda. Secundario: bíceps.",
                "Fuerza",
                "Intermedia",
                espalda,
                biceps
        );

        Ejercicio sentadilla = crearEjercicio(
                "Sentadilla",
                "Ejercicio básico de tren inferior. Principal: pierna. Secundario: glúteo.",
                "Fuerza",
                "Intermedia",
                pierna,
                gluteo
        );

        Ejercicio pesoMuerto = crearEjercicio(
                "Peso muerto",
                "Ejercicio básico de fuerza para cadena posterior. Principal: pierna. Secundarios: espalda y glúteo.",
                "Fuerza",
                "Alta",
                pierna,
                espalda,
                gluteo
        );

        Ejercicio pesoMuertoRumano = crearEjercicio(
                "Peso muerto rumano",
                "Ejercicio de tren inferior con énfasis en cadena posterior. Principal: pierna. Secundario: glúteo.",
                "Fuerza",
                "Intermedia",
                pierna,
                gluteo
        );

        Ejercicio hipThrust = crearEjercicio(
                "Hip thrust",
                "Ejercicio de extensión de cadera. Principal: glúteo. Secundario: pierna.",
                "Fuerza",
                "Intermedia",
                gluteo,
                pierna
        );

        Ejercicio prensa = crearEjercicio(
                "Prensa",
                "Ejercicio de tren inferior realizado en máquina.",
                "Fuerza",
                "Baja",
                pierna,
                gluteo
        );

        Ejercicio zancadas = crearEjercicio(
                "Zancadas",
                "Ejercicio unilateral de pierna. Principal: pierna. Secundario: glúteo.",
                "Fuerza",
                "Intermedia",
                pierna,
                gluteo
        );

        Ejercicio curlFemoral = crearEjercicio(
                "Curl femoral",
                "Ejercicio de aislamiento para la parte posterior de la pierna.",
                "Fuerza",
                "Baja",
                pierna
        );

        Ejercicio extensionCuadriceps = crearEjercicio(
                "Extensión de cuádriceps",
                "Ejercicio de aislamiento para la parte anterior de la pierna.",
                "Fuerza",
                "Baja",
                pierna
        );

        Ejercicio curlBiceps = crearEjercicio(
                "Curl bíceps",
                "Ejercicio de aislamiento para bíceps.",
                "Fuerza",
                "Baja",
                biceps
        );

        Ejercicio curlMartillo = crearEjercicio(
                "Curl martillo",
                "Ejercicio de aislamiento para bíceps y flexores del codo.",
                "Fuerza",
                "Baja",
                biceps
        );

        Ejercicio extensionTriceps = crearEjercicio(
                "Extensión tríceps",
                "Ejercicio de aislamiento para tríceps.",
                "Fuerza",
                "Baja",
                triceps
        );

        Ejercicio pressFrances = crearEjercicio(
                "Press francés",
                "Ejercicio de aislamiento para tríceps realizado con barra o mancuernas.",
                "Fuerza",
                "Intermedia",
                triceps
        );

        Ejercicio plancha = crearEjercicio(
                "Plancha abdominal",
                "Ejercicio de estabilidad para el core.",
                "Fuerza",
                "Baja",
                abdomen
        );

        Ejercicio crunchCable = crearEjercicio(
                "Crunch en polea",
                "Ejercicio de flexión de tronco para abdomen.",
                "Fuerza",
                "Baja",
                abdomen
        );

        Ejercicio elevacionesPiernas = crearEjercicio(
                "Elevaciones de piernas",
                "Ejercicio de abdomen con énfasis en control de pelvis y core.",
                "Fuerza",
                "Intermedia",
                abdomen
        );

        Ejercicio caminar = crearEjercicio(
                "Caminar 30 minutos",
                "Ejercicio cardiovascular suave.",
                "Cardio",
                "Baja",
                cardio
        );

        Ejercicio correrSuave = crearEjercicio(
                "Correr suave",
                "Ejercicio cardiovascular de intensidad moderada. Principal: cardio. Secundario: pierna.",
                "Cardio",
                "Intermedia",
                cardio,
                pierna
        );

        Ejercicio intervalosCinta = crearEjercicio(
                "Intervalos en cinta",
                "Trabajo cardiovascular por intervalos. Principal: cardio. Secundario: pierna.",
                "Cardio",
                "Alta",
                cardio,
                pierna
        );

        Ejercicio bicicleta = crearEjercicio(
                "Bicicleta estática",
                "Ejercicio cardiovascular de bajo impacto. Principal: cardio. Secundario: pierna.",
                "Cardio",
                "Baja",
                cardio,
                pierna
        );

        Ejercicio eliptica = crearEjercicio(
                "Elíptica",
                "Ejercicio cardiovascular de bajo impacto. Principal: cardio. Secundario: pierna.",
                "Cardio",
                "Baja",
                cardio,
                pierna
        );

        Ejercicio nadar = crearEjercicio(
                "Nadar",
                "Ejercicio cardiovascular global. Principal: cardio. Secundarios: espalda y hombro.",
                "Cardio",
                "Intermedia",
                cardio,
                espalda,
                hombro
        );

        Ejercicio remoErgometro = crearEjercicio(
                "Remo ergómetro",
                "Ejercicio cardiovascular con participación de espalda, pierna y core.",
                "Cardio",
                "Intermedia",
                cardio,
                espalda,
                pierna,
                abdomen
        );

        Ejercicio catCow = crearEjercicio(
                "Cat-Cow",
                "Ejercicio de movilidad de columna para alternar flexión y extensión.",
                "Movilidad",
                "Baja",
                espalda,
                abdomen
        );

        Ejercicio rotacionesToracicas = crearEjercicio(
                "Rotaciones torácicas en medio arrodillado",
                "Ejercicio de movilidad torácica para mejorar la rotación del tronco.",
                "Movilidad",
                "Baja",
                espalda,
                hombro
        );

        Ejercicio worldsGreatestStretch = crearEjercicio(
                "World's Greatest Stretch",
                "Ejercicio dinámico global con zancada, apertura de cadera y rotación torácica.",
                "Movilidad",
                "Intermedia",
                pierna,
                espalda,
                gluteo
        );

        Ejercicio cossackSquat = crearEjercicio(
                "Cossack Squat",
                "Ejercicio de movilidad lateral de cadera, aductores y tren inferior.",
                "Movilidad",
                "Intermedia",
                pierna,
                gluteo
        );

        Ejercicio asianSquat = crearEjercicio(
                "Asian Squat",
                "Posición de sentadilla profunda para movilidad de cadera, rodilla y tobillo.",
                "Movilidad",
                "Intermedia",
                pierna,
                gluteo
        );

        Ejercicio hipSwitches = crearEjercicio(
                "90/90 Hip Switches",
                "Ejercicio de movilidad de cadera basado en rotación interna y externa.",
                "Movilidad",
                "Intermedia",
                pierna,
                gluteo
        );

        Ejercicio wallSlides = crearEjercicio(
                "Wall Slides",
                "Ejercicio de movilidad y control escapular realizado contra la pared.",
                "Movilidad",
                "Baja",
                hombro,
                espalda
        );

        Ejercicio serratusPunch = crearEjercicio(
                "Serratus Punch",
                "Ejercicio de activación y control escapular centrado en el serrato anterior.",
                "Movilidad",
                "Baja",
                hombro,
                espalda
        );

        Ejercicio yRaise = crearEjercicio(
                "Y-Raise",
                "Ejercicio de estabilidad escapular y control del hombro en forma de Y.",
                "Movilidad",
                "Baja",
                hombro,
                espalda
        );

        Deportista noPainNoPaella = crearDeportista("NoPainNoPaella", "nopain.nopaella@gymbook.com", "Principiante");
        Deportista gymBro = crearDeportista("GymBroGranada", "gymbro.granada@gymbook.com", "Intermedio");
        Deportista gymSister = crearDeportista("GymSister_92", "gymsister92@gymbook.com", "Intermedio");
        Deportista levantadorDeHierros = crearDeportista("LevantadorDeHierros", "levantador.hierros@gymbook.com", "Avanzado");
        Deportista aceroParaLosBarcos = crearDeportista("AceroParaLosBarcos", "acero.barcos@gymbook.com", "Avanzado");
        Deportista cardioLento = crearDeportista("CardioLento", "cardio.lento@gymbook.com", "Principiante");
        Deportista bancaONada = crearDeportista("BancaONada", "bancaonada@gymbook.com", "Intermedio");
        Deportista sentadillaZen = crearDeportista("SentadillaZen", "sentadilla.zen@gymbook.com", "Intermedio");
        Deportista hierroYPaciencia = crearDeportista("HierroYPaciencia", "hierro.paciencia@gymbook.com", "Intermedio");
        crearDeportistasAleatorios(20);

        Rutina torsoPierna = crearRutina("Torso/Pierna 4 días", "Fuerza e hipertrofia", null);
        crearDia(torsoPierna, 1, "Torso A", "Día de torso con énfasis en empuje horizontal.", pressBanca, dominadas, remoBarra, pressMilitar, extensionTriceps);
        crearDia(torsoPierna, 2, "Pierna A", "Día de pierna con trabajo de fuerza.", sentadilla, pesoMuertoRumano, prensa, caminar);
        crearDia(torsoPierna, 3, "Torso B", "Día de torso con variantes de empuje y tracción.", pressInclinado, jalonAlPecho, remoSentado, elevacionesLaterales, curlBiceps, plancha);
        crearDia(torsoPierna, 4, "Pierna B", "Día de pierna complementario con cardio.", pesoMuerto, zancadas, bicicleta);
        actualizarDiasSemana(torsoPierna, 4);

        Rutina fullbody = crearRutina("Fullbody 3 días", "Acondicionamiento general", null);
        crearDia(fullbody, 1, "Fullbody A", "Día de cuerpo completo con ejercicios básicos.", pressBanca, remoBarra, sentadilla, plancha);
        crearDia(fullbody, 2, "Fullbody B", "Día de cuerpo completo con tracción, pierna y cardio.", dominadas, pressMilitar, pesoMuertoRumano, correrSuave);
        crearDia(fullbody, 3, "Cardio suave", "Sesión simple de cardio de baja intensidad.", caminar, bicicleta, eliptica, nadar);
        actualizarDiasSemana(fullbody, 3);

        Rutina movilidad = crearRutina("Movilidad general", "Mantener movilidad general, cadera y estabilidad escapular", null);
        crearDia(movilidad, 1, "Movilidad", "Sesión centrada en cadera, columna torácica y control escapular.", catCow, rotacionesToracicas, worldsGreatestStretch, cossackSquat, asianSquat, hipSwitches, wallSlides, serratusPunch, yRaise);
        actualizarDiasSemana(movilidad, 1);

        Rutina principiante = crearRutina("Principiante 3 días", "Aprender básicos y ganar constancia", null);
        crearDia(principiante, 1, "Día A", "Primer día con ejercicios sencillos de cuerpo completo.", flexiones, jalonAlPecho, prensa, plancha);
        crearDia(principiante, 2, "Día B", "Segundo día con empuje, tracción y tren inferior.", pressBanca, remoSentado, zancadas, caminar);
        crearDia(principiante, 3, "Día C", "Tercer día suave para consolidar técnica y movilidad.", sentadilla, pressMilitar, bicicleta, catCow, wallSlides);
        actualizarDiasSemana(principiante, 3);

        Rutina fuerza5x5 = crearRutina("Fuerza 5x5", "Rutina básica de fuerza con progresión simple", null);
        crearDia(fuerza5x5, 1, "Fuerza A", "Día centrado en sentadilla, banca y remo.", sentadilla, pressBanca, remoBarra, plancha);
        crearDia(fuerza5x5, 2, "Fuerza B", "Día centrado en peso muerto y empuje vertical.", pesoMuerto, pressMilitar, dominadas, crunchCable);
        crearDia(fuerza5x5, 3, "Fuerza C", "Día de básicos con variantes moderadas.", sentadilla, pressInclinado, remoPechoApoyado, curlBiceps, extensionTriceps);
        actualizarDiasSemana(fuerza5x5, 3);

        Rutina cardioMovilidad = crearRutina("Cardio y movilidad", "Mejorar resistencia y mantener articulaciones sanas", null);
        crearDia(cardioMovilidad, 1, "Cardio base", "Sesión de cardio moderado y bajo impacto.", caminar, bicicleta, eliptica);
        crearDia(cardioMovilidad, 2, "Movilidad cadera", "Trabajo suave de cadera, columna y pierna.", catCow, worldsGreatestStretch, hipSwitches, asianSquat);
        crearDia(cardioMovilidad, 3, "Cardio mixto", "Cardio variado con énfasis en resistencia general.", correrSuave, remoErgometro, nadar);
        actualizarDiasSemana(cardioMovilidad, 3);

        Rutina baseNoPainNoPaella = crearRutina("Base de fuerza 3 días", "Rutina sencilla para volver a entrenar con básicos", noPainNoPaella);
        crearDia(baseNoPainNoPaella, 1, "Básicos A", "Día de técnica con empuje, tracción y pierna.", pressBanca, remoSentado, prensa, plancha);
        crearDia(baseNoPainNoPaella, 2, "Básicos B", "Día de fuerza moderada y cardio suave.", sentadilla, pressMilitar, jalonAlPecho, caminar);
        crearDia(baseNoPainNoPaella, 3, "Básicos C", "Día de cuerpo completo con movilidad final.", pressInclinado, pesoMuertoRumano, bicicleta, wallSlides);
        actualizarDiasSemana(baseNoPainNoPaella, 3);

        Rutina cardioInicio = crearRutina("Cardio inicio 2 días", "Rutina sencilla para crear hábito cardiovascular", cardioLento);
        crearDia(cardioInicio, 1, "Cardio suave", "Sesión de bajo impacto para empezar a moverse.", caminar, bicicleta, catCow);
        crearDia(cardioInicio, 2, "Cardio mixto", "Trabajo sencillo de resistencia general.", eliptica, remoErgometro, wallSlides);
        actualizarDiasSemana(cardioInicio, 2);

        Rutina pechoBaseBanca = crearRutina("Pecho base 3 días", "Rutina de pecho para mejorar técnica y volumen", bancaONada);
        crearDia(pechoBaseBanca, 1, "Empuje básico", "Día de press banca con accesorios sencillos.", pressBanca, pressMaquinaPecho, flexionesInclinadas, extensionTriceps);
        crearDia(pechoBaseBanca, 2, "Pecho controlado", "Día de recorrido y control muscular.", pressMancuernas, aperturasMancuernas, pecDeck, plancha);
        crearDia(pechoBaseBanca, 3, "Pecho completo", "Día mixto con empuje horizontal e inclinación.", pressInclinado, pressDeclinado, crucePoleas, elevacionesLaterales);
        actualizarDiasSemana(pechoBaseBanca, 3);

        Rutina bancaTecnica = crearRutina("Banca técnica 2 días", "Mejorar press banca sin acumular demasiada fatiga", bancaONada);
        crearDia(bancaTecnica, 1, "Técnica", "Día de técnica de empuje y espalda de apoyo.", pressBanca, remoSentado, facePull, pressMaquinaPecho);
        crearDia(bancaTecnica, 2, "Volumen", "Día de volumen moderado de pecho y tríceps.", pressMancuernas, fondos, crucePoleas, extensionTriceps);
        actualizarDiasSemana(bancaTecnica, 2);

        Rutina piernaTecnica = crearRutina("Pierna técnica 3 días", "Rutina de pierna para mejorar patrones básicos", sentadillaZen);
        crearDia(piernaTecnica, 1, "Sentadilla", "Día centrado en sentadilla y cuádriceps.", sentadilla, prensa, extensionCuadriceps, plancha);
        crearDia(piernaTecnica, 2, "Cadena posterior", "Día de femoral, glúteo y control de cadera.", pesoMuertoRumano, hipThrust, curlFemoral, hipSwitches);
        crearDia(piernaTecnica, 3, "Unilateral", "Día de zancadas y movilidad de pierna.", zancadas, cossackSquat, asianSquat, bicicleta);
        actualizarDiasSemana(piernaTecnica, 3);

        Rutina lowerMovilidad = crearRutina("Lower movilidad 2 días", "Mantener movilidad y fuerza de tren inferior", sentadillaZen);
        crearDia(lowerMovilidad, 1, "Movilidad cadera", "Trabajo de cadera, tobillo y control de sentadilla.", worldsGreatestStretch, cossackSquat, asianSquat, hipSwitches);
        crearDia(lowerMovilidad, 2, "Pierna suave", "Sesión ligera de pierna y cardio bajo impacto.", prensa, zancadas, caminar, catCow);
        actualizarDiasSemana(lowerMovilidad, 2);

        Rutina torsoHipertrofiaHierro = crearRutina("Torso hipertrofia 4 días", "Rutina de torso con volumen equilibrado", hierroYPaciencia);
        crearDia(torsoHipertrofiaHierro, 1, "Pecho", "Día centrado en pecho y tríceps.", pressBanca, pressInclinado, pecDeck, pressFrances);
        crearDia(torsoHipertrofiaHierro, 2, "Espalda", "Día centrado en tracción vertical y horizontal.", dominadas, remoBarra, jalonAlPecho, curlBiceps);
        crearDia(torsoHipertrofiaHierro, 3, "Hombro", "Día centrado en hombro y estabilidad escapular.", pressMilitar, elevacionesLaterales, facePull, yRaise);
        crearDia(torsoHipertrofiaHierro, 4, "Torso mixto", "Día mixto de empuje y tracción.", pressMancuernas, remoPechoApoyado, crucePoleas, curlMartillo);
        actualizarDiasSemana(torsoHipertrofiaHierro, 4);

        Rutina gluteoCoreHierro = crearRutina("Glúteo y core 3 días", "Rutina de glúteo con trabajo de abdomen", hierroYPaciencia);
        crearDia(gluteoCoreHierro, 1, "Glúteo fuerza", "Día de hip thrust y cadena posterior.", hipThrust, pesoMuertoRumano, zancadas, plancha);
        crearDia(gluteoCoreHierro, 2, "Core", "Día de abdomen y cardio suave.", plancha, crunchCable, elevacionesPiernas, bicicleta);
        crearDia(gluteoCoreHierro, 3, "Glúteo volumen", "Día de volumen de pierna y glúteo.", prensa, hipThrust, curlFemoral, hipSwitches);
        actualizarDiasSemana(gluteoCoreHierro, 3);

        Rutina upperLowerGymBro = crearRutina("Upper/Lower 4 días", "Rutina equilibrada de torso y pierna", gymBro);
        crearDia(upperLowerGymBro, 1, "Upper A", "Torso con empuje horizontal y tracción pesada.", pressBanca, dominadas, remoBarra, elevacionesLaterales, extensionTriceps);
        crearDia(upperLowerGymBro, 2, "Lower A", "Pierna con prioridad a sentadilla y cadena posterior.", sentadilla, pesoMuertoRumano, prensa, plancha);
        crearDia(upperLowerGymBro, 3, "Upper B", "Torso con empuje inclinado y espalda en polea.", pressInclinado, jalonAlPecho, remoSentado, curlBiceps, pressFrances);
        crearDia(upperLowerGymBro, 4, "Lower B", "Pierna complementaria con unilateral y cardio suave.", pesoMuerto, zancadas, curlFemoral, bicicleta);
        actualizarDiasSemana(upperLowerGymBro, 4);

        Rutina pechoEspaldaGymBro = crearRutina("Pecho/Espalda 3 días", "Rutina centrada en torso para mejorar empuje y tracción", gymBro);
        crearDia(pechoEspaldaGymBro, 1, "Empuje", "Día centrado en pecho, hombro y tríceps.", pressBanca, pressInclinado, pressMancuernas, fondos, extensionTriceps);
        crearDia(pechoEspaldaGymBro, 2, "Tracción", "Día centrado en espalda y bíceps.", dominadas, remoBarra, jalonAlPecho, remoSentado, curlBiceps);
        crearDia(pechoEspaldaGymBro, 3, "Torso mixto", "Día mixto de torso con volumen moderado.", pressInclinado, remoPechoApoyado, elevacionesLaterales, facePull, curlMartillo);
        actualizarDiasSemana(pechoEspaldaGymBro, 3);

        Rutina gluteoGymSister = crearRutina("Glúteo y pierna 4 días", "Trabajo de tren inferior con énfasis en glúteo", gymSister);
        crearDia(gluteoGymSister, 1, "Glúteo A", "Día centrado en hip thrust y fuerza de cadera.", hipThrust, sentadilla, zancadas, plancha);
        crearDia(gluteoGymSister, 2, "Torso suave", "Día de torso para mantener equilibrio muscular.", pressInclinado, jalonAlPecho, remoSentado, elevacionesLaterales);
        crearDia(gluteoGymSister, 3, "Pierna", "Día centrado en pierna completa.", prensa, pesoMuertoRumano, extensionCuadriceps, curlFemoral);
        crearDia(gluteoGymSister, 4, "Glúteo B", "Día complementario de glúteo, unilateral y cardio.", hipThrust, zancadas, bicicleta, hipSwitches);
        actualizarDiasSemana(gluteoGymSister, 4);

        Rutina maquinasGymSister = crearRutina("Fullbody máquinas 3 días", "Rutina accesible usando principalmente máquinas", gymSister);
        crearDia(maquinasGymSister, 1, "Máquinas A", "Día con prensa, jalón y press inclinado.", prensa, jalonAlPecho, pressInclinado, plancha);
        crearDia(maquinasGymSister, 2, "Máquinas B", "Día con remo, pierna y hombro.", remoSentado, extensionCuadriceps, curlFemoral, elevacionesLaterales);
        crearDia(maquinasGymSister, 3, "Máquinas C", "Día de repaso general con cardio final.", pressBanca, remoPechoApoyado, hipThrust, eliptica);
        actualizarDiasSemana(maquinasGymSister, 3);

        Rutina movilidadGymSister = crearRutina("Movilidad cadera 2 días", "Sesiones cortas para mejorar cadera y columna", gymSister);
        crearDia(movilidadGymSister, 1, "Cadera A", "Trabajo de movilidad de cadera y tobillo.", worldsGreatestStretch, cossackSquat, asianSquat, hipSwitches);
        crearDia(movilidadGymSister, 2, "Cadera B", "Movilidad suave con control escapular.", catCow, rotacionesToracicas, wallSlides, serratusPunch);
        actualizarDiasSemana(movilidadGymSister, 2);

        Rutina powerbuilding = crearRutina("Powerbuilding 4 días", "Fuerza en básicos con volumen de hipertrofia", levantadorDeHierros);
        crearDia(powerbuilding, 1, "Banca pesado", "Día de banca pesada con accesorios de empuje.", pressBanca, pressInclinado, fondos, extensionTriceps, facePull);
        crearDia(powerbuilding, 2, "Pierna pesado", "Día de sentadilla y cadena posterior.", sentadilla, pesoMuertoRumano, prensa, crunchCable);
        crearDia(powerbuilding, 3, "Torso volumen", "Volumen de torso para pecho, espalda y hombro.", pressInclinado, remoBarra, jalonAlPecho, elevacionesLaterales, curlBiceps);
        crearDia(powerbuilding, 4, "Peso muerto", "Día centrado en peso muerto y espalda.", pesoMuerto, dominadas, remoPechoApoyado, plancha);
        actualizarDiasSemana(powerbuilding, 4);

        Rutina bancaEspecializacion = crearRutina("Especialización banca 3 días", "Aumentar frecuencia y técnica en press banca", levantadorDeHierros);
        crearDia(bancaEspecializacion, 1, "Banca técnica", "Día de banca controlada con espalda de apoyo.", pressBanca, remoSentado, facePull, extensionTriceps);
        crearDia(bancaEspecializacion, 2, "Banca volumen", "Día de volumen con variantes inclinadas y aislamiento de pecho.", pressInclinado, pressBanca, aperturasMancuernas, elevacionesLaterales, pressFrances);
        crearDia(bancaEspecializacion, 3, "Banca intensidad", "Día pesado con accesorios básicos.", pressBanca, fondos, dominadas, plancha);
        actualizarDiasSemana(bancaEspecializacion, 3);

        Rutina fuerzaAvanzada = crearRutina("Fuerza avanzada 5x5", "Rutina de básicos con alta exigencia técnica", levantadorDeHierros);
        crearDia(fuerzaAvanzada, 1, "Básicos A", "Día pesado de sentadilla, banca y remo.", sentadilla, pressBanca, remoBarra);
        crearDia(fuerzaAvanzada, 2, "Básicos B", "Día pesado de peso muerto y press militar.", pesoMuerto, pressMilitar, dominadas);
        crearDia(fuerzaAvanzada, 3, "Básicos C", "Día de variantes con volumen medio.", sentadilla, pressInclinado, remoPechoApoyado, crunchCable);
        actualizarDiasSemana(fuerzaAvanzada, 3);

        Rutina torsoPesado = crearRutina("Torso pesado 2 días", "Dos sesiones intensas de torso por semana", levantadorDeHierros);
        crearDia(torsoPesado, 1, "Torso empuje", "Día pesado de empuje y accesorios.", pressBanca, pressMilitar, fondos, extensionTriceps);
        crearDia(torsoPesado, 2, "Torso tracción", "Día pesado de tracción y bíceps.", dominadas, remoBarra, remoPechoApoyado, curlBiceps);
        actualizarDiasSemana(torsoPesado, 2);

        Rutina piernaFuerza = crearRutina("Pierna fuerza 2 días", "Pierna con prioridad a sentadilla y peso muerto", levantadorDeHierros);
        crearDia(piernaFuerza, 1, "Sentadilla", "Día centrado en sentadilla y cuádriceps.", sentadilla, prensa, extensionCuadriceps, plancha);
        crearDia(piernaFuerza, 2, "Cadena posterior", "Día centrado en peso muerto y femoral.", pesoMuerto, pesoMuertoRumano, curlFemoral, hipThrust);
        actualizarDiasSemana(piernaFuerza, 2);

        Rutina pullDominante = crearRutina("Pull dominante 3 días", "Rutina de espalda y bíceps con mucho volumen", levantadorDeHierros);
        crearDia(pullDominante, 1, "Vertical", "Día de tracción vertical.", dominadas, jalonAlPecho, facePull, curlBiceps);
        crearDia(pullDominante, 2, "Horizontal", "Día de tracción horizontal.", remoBarra, remoSentado, remoPechoApoyado, curlMartillo);
        crearDia(pullDominante, 3, "Mixto", "Día mixto con espalda y core.", dominadas, remoPechoApoyado, plancha, crunchCable);
        actualizarDiasSemana(pullDominante, 3);

        Rutina hibridaFuerzaCardio = crearRutina("Híbrida fuerza-cardio 5 días", "Combina fuerza, resistencia y movilidad", aceroParaLosBarcos);
        crearDia(hibridaFuerzaCardio, 1, "Fuerza torso", "Torso de fuerza con accesorios básicos.", pressBanca, dominadas, pressMilitar, remoBarra);
        crearDia(hibridaFuerzaCardio, 2, "Cardio base", "Cardio moderado para mejorar resistencia.", correrSuave, bicicleta, eliptica);
        crearDia(hibridaFuerzaCardio, 3, "Fuerza pierna", "Pierna de fuerza con básicos.", sentadilla, pesoMuertoRumano, prensa, plancha);
        crearDia(hibridaFuerzaCardio, 4, "Intervalos", "Cardio intenso por intervalos.", intervalosCinta, remoErgometro, crunchCable);
        crearDia(hibridaFuerzaCardio, 5, "Movilidad", "Sesión de descarga y movilidad general.", catCow, worldsGreatestStretch, wallSlides, hipSwitches);
        actualizarDiasSemana(hibridaFuerzaCardio, 5);

        Rutina pplVolumen = crearRutina("Push Pull Legs alto volumen", "Rutina de seis días con enfoque de hipertrofia", aceroParaLosBarcos);
        crearDia(pplVolumen, 1, "Push A", "Empuje con prioridad a pecho.", pressBanca, pressInclinado, crucePoleas, elevacionesLaterales, extensionTriceps);
        crearDia(pplVolumen, 2, "Pull A", "Tracción con prioridad a espalda.", dominadas, remoBarra, jalonAlPecho, curlBiceps);
        crearDia(pplVolumen, 3, "Legs A", "Pierna completa con énfasis en sentadilla.", sentadilla, prensa, curlFemoral, plancha);
        crearDia(pplVolumen, 4, "Push B", "Empuje con prioridad a hombro.", pressMilitar, fondos, elevacionesLaterales, pressFrances);
        crearDia(pplVolumen, 5, "Pull B", "Tracción con volumen de espalda y bíceps.", remoPechoApoyado, remoSentado, facePull, curlMartillo);
        crearDia(pplVolumen, 6, "Legs B", "Pierna con énfasis en cadena posterior.", pesoMuertoRumano, hipThrust, zancadas, bicicleta);
        actualizarDiasSemana(pplVolumen, 6);

        Rutina espaldaBrutal = crearRutina("Espalda brutal 4 días", "Especialización de espalda con trabajo de bíceps", aceroParaLosBarcos);
        crearDia(espaldaBrutal, 1, "Vertical pesado", "Tracción vertical pesada.", dominadas, jalonAlPecho, curlBiceps, plancha);
        crearDia(espaldaBrutal, 2, "Horizontal pesado", "Remo pesado y control escapular.", remoBarra, remoPechoApoyado, facePull, curlMartillo);
        crearDia(espaldaBrutal, 3, "Volumen", "Volumen de espalda en polea y máquina.", jalonAlPecho, remoSentado, remoPechoApoyado, crunchCable);
        crearDia(espaldaBrutal, 4, "Técnica", "Día suave de técnica, hombro posterior y movilidad.", facePull, wallSlides, serratusPunch, catCow);
        actualizarDiasSemana(espaldaBrutal, 4);

        Rutina cardioBase = crearRutina("Cardio base 4 días", "Construir resistencia sin castigar articulaciones", aceroParaLosBarcos);
        crearDia(cardioBase, 1, "Zona 2", "Cardio suave y constante.", caminar, bicicleta);
        crearDia(cardioBase, 2, "Piscina", "Trabajo cardiovascular global en piscina.", nadar, catCow, wallSlides);
        crearDia(cardioBase, 3, "Mixto", "Cardio variado de intensidad media.", eliptica, remoErgometro);
        crearDia(cardioBase, 4, "Intervalos suaves", "Intervalos controlados sin llegar al máximo.", correrSuave, bicicleta, hipSwitches);
        actualizarDiasSemana(cardioBase, 4);

        Rutina movilidadTotal = crearRutina("Movilidad total 3 días", "Movilidad para cadera, columna y hombro", aceroParaLosBarcos);
        crearDia(movilidadTotal, 1, "Cadera", "Movilidad de cadera y tren inferior.", worldsGreatestStretch, cossackSquat, asianSquat, hipSwitches);
        crearDia(movilidadTotal, 2, "Torácica", "Movilidad de columna y rotación torácica.", catCow, rotacionesToracicas, wallSlides);
        crearDia(movilidadTotal, 3, "Escápula", "Control escapular y hombro.", wallSlides, serratusPunch, yRaise, facePull);
        actualizarDiasSemana(movilidadTotal, 3);

        Rutina fullbodyPesado = crearRutina("Fullbody pesado 3 días", "Cuerpo completo con básicos exigentes", aceroParaLosBarcos);
        crearDia(fullbodyPesado, 1, "Pesado A", "Día completo con banca y sentadilla.", pressBanca, sentadilla, remoBarra, plancha);
        crearDia(fullbodyPesado, 2, "Pesado B", "Día completo con peso muerto y press militar.", pesoMuerto, pressMilitar, dominadas, crunchCable);
        crearDia(fullbodyPesado, 3, "Pesado C", "Día completo con variantes y accesorios.", pressMancuernas, pesoMuertoRumano, remoPechoApoyado, fondos);
        actualizarDiasSemana(fullbodyPesado, 3);
        }
        /**
         * Normaliza un texto para utilizarlo como alias de usuario.
         *
         * <p>Elimina tildes y caracteres especiales generados por Faker, dejando
         * solo letras y números. Si el resultado queda vacío, se usa un alias
         * genérico.</p>
         *
         * @param texto texto original generado por Faker.
         * @return texto normalizado para usar como alias.
         */

        private String normalizarAlias(String texto) {
        String textoNormalizado = Normalizer.normalize(texto, Normalizer.Form.NFD);

        textoNormalizado = textoNormalizado.replaceAll("\\p{M}", "");
        textoNormalizado = textoNormalizado.replaceAll("[^A-Za-z0-9]", "");

        if (textoNormalizado.isBlank()) {
                textoNormalizado = "Deportista";
        }

        return textoNormalizado;
        }
        /**
         * Crea deportistas aleatorios usando Faker.
         *
         * <p>Estos deportistas representan usuarios casuales de la aplicación. Se
         * crean como principiantes porque inicialmente no tienen rutinas aportadas.</p>
         *
         * @param cantidad número de deportistas aleatorios que se quieren crear.
         */

        private void crearDeportistasAleatorios(int cantidad) {
        for (int i = 0; i < cantidad; i++) {
                String nombreBase = normalizarAlias(faker.name().firstName());
                String nombre = nombreBase + faker.number().numberBetween(10, 99);
                String email = nombre.toLowerCase(Locale.ROOT) + "@gymbook.com";

                crearDeportista(nombre, email, "Principiante");
        }
}
        /**
         * Crea y guarda un deportista.
         *
         * @param nombre nombre o alias del deportista.
         * @param email correo electrónico del deportista.
         * @param nivel nivel asignado al deportista.
         * @return deportista guardado en la base de datos.
         */
        private Deportista crearDeportista(String nombre, String email, String nivel) {
        Deportista deportista = new Deportista();

        deportista.setNombre(nombre);
        deportista.setEmail(email);
        deportista.setNivel(nivel);

        return deportistaRepository.save(deportista);
        }
        /**
         * Crea y guarda una rutina.
         *
         * @param nombre nombre de la rutina.
         * @param objetivo objetivo principal de la rutina.
         * @param deportista deportista asociado, o {@code null} si es una rutina general.
         * @return rutina guardada en la base de datos.
         */

        private Rutina crearRutina(String nombre, String objetivo, Deportista deportista) {
        Rutina rutina = new Rutina();

        rutina.setNombre(nombre);
        rutina.setObjetivo(objetivo);
        rutina.setDiasSemana(0);
        rutina.setDeportista(deportista);

        return rutinaRepository.save(rutina);
        }
        /**
         * Actualiza el número de días semanales de una rutina.
         *
         * @param rutina rutina que se quiere actualizar.
         * @param diasSemana número de días de entrenamiento por semana.
         */

        private void actualizarDiasSemana(Rutina rutina, int diasSemana) {
                rutina.setDiasSemana(diasSemana);
                rutinaRepository.save(rutina);
        }
        /**
         * Crea y guarda un día de rutina con sus ejercicios asociados.
         *
         * <p>El parámetro de ejercicios usa varargs para poder pasar varios
         * ejercicios sin crear una lista manual en cada llamada.</p>
         *
         * @param rutina rutina a la que pertenece el día.
         * @param ordenDia posición del día dentro de la rutina.
         * @param nombre nombre del día de rutina.
         * @param descripcion descripción del contenido del día.
         * @param ejercicios ejercicios asociados al día.
         * @return día de rutina guardado en la base de datos.
         */

        private DiaRutina crearDia(Rutina rutina,
                                int ordenDia,
                                String nombre,
                                String descripcion,
                                Ejercicio... ejercicios) {
                DiaRutina diaRutina = new DiaRutina();

                diaRutina.setRutina(rutina);
                diaRutina.setOrdenDia(ordenDia);
                diaRutina.setNombre(nombre);
                diaRutina.setDescripcion(descripcion);

                for (Ejercicio ejercicio : ejercicios) {
                diaRutina.addEjercicio(ejercicio);
                }

                return diaRutinaRepository.save(diaRutina);
        }
        /**
         * Crea y guarda un grupo muscular.
         *
         * @param nombre nombre del grupo muscular.
         * @param descripcion descripción del grupo muscular.
         * @return grupo muscular guardado en la base de datos.
         */

        private GrupoMuscular crearGrupoMuscular(String nombre, String descripcion) {
                GrupoMuscular grupoMuscular = new GrupoMuscular();

                grupoMuscular.setNombre(nombre);
                grupoMuscular.setDescripcion(descripcion);

                return grupoMuscularRepository.save(grupoMuscular);
        }
        /**
         * Crea y guarda un ejercicio con sus grupos musculares asociados.
         *
         * <p>El parámetro de grupos musculares usa varargs para poder asociar uno
         * o varios grupos musculares sin crear una lista manual en cada llamada.</p>
         *
         * @param nombre nombre del ejercicio.
         * @param descripcion descripción del ejercicio.
         * @param tipo tipo de ejercicio, como fuerza, cardio o movilidad.
         * @param dificultad dificultad del ejercicio.
         * @param gruposMusculares grupos musculares asociados al ejercicio.
         * @return ejercicio guardado en la base de datos.
         */

        private Ejercicio crearEjercicio(String nombre,
                                        String descripcion,
                                        String tipo,
                                        String dificultad,
                                        GrupoMuscular... gruposMusculares) {
                Ejercicio ejercicio = new Ejercicio();

                ejercicio.setNombre(nombre);
                ejercicio.setDescripcion(descripcion);
                ejercicio.setTipo(tipo);
                ejercicio.setDificultad(dificultad);

                for (GrupoMuscular grupoMuscular : gruposMusculares) {
                ejercicio.addGrupoMuscular(grupoMuscular);
                }

                return ejercicioRepository.save(ejercicio);
        }
        }
