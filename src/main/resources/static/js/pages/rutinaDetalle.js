import { crearNavbar } from "../components/navbar.js";
import { obtenerRutinaPorId } from "../api/rutinaAPI.js";
import { obtenerDiasRutina, eliminarDiaRutina } from "../api/diaRutinaAPI.js";

const navbar = document.getElementById("navbar");
const detalleRutina = document.getElementById("detalleRutina");
const botonesDiasRutina = document.getElementById("botonesDiasRutina");
const contenidoDiasRutina = document.getElementById("contenidoDiasRutina");
const mensaje = document.getElementById("mensaje");

let rutinaActual = null;
let diasDeEstaRutina = [];

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDetalleRutina();
}

async function cargarDetalleRutina() {
    const parametros = new URLSearchParams(window.location.search);
    const id = parametros.get("id");

    try {
        const rutina = await obtenerRutinaPorId(id);
        const diasRutina = await obtenerDiasRutina();

        rutinaActual = rutina;
        diasDeEstaRutina = filtrarDiasDeRutina(rutina.id, diasRutina);
        diasDeEstaRutina = ordenarDiasPorOrden(diasDeEstaRutina);

        pintarDetalleRutina(rutinaActual, diasDeEstaRutina);
        pintarBotonesDias(rutinaActual, diasDeEstaRutina);
        pintarContenidoDias(rutinaActual, diasDeEstaRutina);
        prepararBotonesBorrarDia();
    } catch (error) {
        mostrarMensaje("No se pudo cargar la rutina.", "error");
    }
}

function pintarDetalleRutina(rutina, diasRutina) {
    const autor = obtenerAutorRutina(rutina);

    detalleRutina.innerHTML = `
        <p><strong>Nombre:</strong> ${rutina.nombre}</p>
        <p><strong>Objetivo:</strong> ${rutina.objetivo}</p>
        <p><strong>Días configurados:</strong> ${diasRutina.length}</p>
        <p><strong>Autor:</strong> ${autor}</p>

        <div class="actions actions--wrap">
            <a class="button button--secondary" href="rutinaEditar.html?id=${rutina.id}">Editar datos generales</a>
        </div>
    `;
}

function pintarBotonesDias(rutina, diasRutina) {
    botonesDiasRutina.innerHTML = "";

    diasRutina.forEach(diaRutina => {
        const enlace = document.createElement("a");

        enlace.className = "button button--secondary";
        enlace.href = `diaRutinaEditar.html?id=${diaRutina.id}`;
        enlace.textContent = obtenerTituloDia(diaRutina);

        botonesDiasRutina.appendChild(enlace);
    });

    const enlaceNuevo = document.createElement("a");
    enlaceNuevo.className = "button";
    enlaceNuevo.href = `diaRutinaNuevo.html?rutinaId=${rutina.id}&ordenDia=${calcularSiguienteOrdenDia(diasRutina)}`;
    enlaceNuevo.textContent = "Añadir día";

    botonesDiasRutina.appendChild(enlaceNuevo);
}

function pintarContenidoDias(rutina, diasRutina) {
    contenidoDiasRutina.innerHTML = "";

    if (diasRutina.length === 0) {
        contenidoDiasRutina.innerHTML = `
            <article class="day-card">
                <div class="day-card__header">
                    <h4>Sin días configurados</h4>
                    <a class="button button--secondary" href="diaRutinaNuevo.html?rutinaId=${rutina.id}&ordenDia=1">Crear primer día</a>
                </div>

                <p>Esta rutina todavía no tiene días de entrenamiento guardados.</p>
            </article>
        `;
    } else {
        diasRutina.forEach(diaRutina => {
            const article = document.createElement("article");

            article.className = "day-card";

            article.innerHTML = `
                <div class="day-card__header">
                    <h4>${obtenerTituloDia(diaRutina)}</h4>

                    <div class="actions">
                        <a class="button button--secondary" href="diaRutinaEditar.html?id=${diaRutina.id}">Editar día</a>
                        <button class="button button--danger day-card__delete" type="button" data-id="${diaRutina.id}">Borrar día</button>
                    </div>
                </div>

                <p><strong>Descripción:</strong> ${diaRutina.descripcion}</p>
                <p><strong>Ejercicios:</strong> ${obtenerTextoEjercicios(diaRutina)}</p>
            `;

            contenidoDiasRutina.appendChild(article);
        });
    }
}

function filtrarDiasDeRutina(rutinaId, diasRutina) {
    const diasFiltrados = [];

    diasRutina.forEach(diaRutina => {
        if (diaRutina.rutina !== null && diaRutina.rutina.id === rutinaId) {
            diasFiltrados.push(diaRutina);
        }
    });

    return diasFiltrados;
}

function ordenarDiasPorOrden(diasRutina) {
    return diasRutina.sort((diaA, diaB) => diaA.ordenDia - diaB.ordenDia);
}

function calcularSiguienteOrdenDia(diasRutina) {
    let siguienteOrden = 1;

    diasRutina.forEach(diaRutina => {
        if (diaRutina.ordenDia >= siguienteOrden) {
            siguienteOrden = diaRutina.ordenDia + 1;
        }
    });

    return siguienteOrden;
}

function prepararBotonesBorrarDia() {
    const botonesBorrar = document.querySelectorAll(".day-card__delete");

    botonesBorrar.forEach(boton => {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            await borrarDiaRutina(id);
        });
    });
}

async function borrarDiaRutina(id) {
    const confirmar = confirm("¿Seguro que quieres borrar este día de rutina?");

    if (confirmar) {
        try {
            await eliminarDiaRutina(id);
            mostrarMensaje("Día de rutina borrado correctamente.", "success");
            await cargarDetalleRutina();
        } catch (error) {
            mostrarMensaje("No se pudo borrar el día de rutina.", "error");
        }
    }
}

function obtenerTituloDia(diaRutina) {
    let titulo = `Día ${diaRutina.ordenDia}`;

    if (diaRutina.nombre !== null && diaRutina.nombre !== undefined && diaRutina.nombre.trim() !== "") {
        titulo = `${titulo} - ${diaRutina.nombre}`;
    }

    return titulo;
}

function obtenerAutorRutina(rutina) {
    let autor = "GymBook";

    if (rutina.deportista !== null) {
        autor = rutina.deportista.nombre;
    }

    return autor;
}

function obtenerTextoEjercicios(diaRutina) {
    let texto = "Sin ejercicios asignados";

    if (diaRutina.ejercicios !== null && diaRutina.ejercicios.length > 0) {
        texto = diaRutina.ejercicios.map(ejercicio => ejercicio.nombre).join(", ");
    }

    return texto;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}