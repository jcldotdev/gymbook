import { crearNavbar } from "../components/navbar.js";
import { obtenerDiaRutinaPorId } from "../api/diaRutinaAPI.js";

const navbar = document.getElementById("navbar");
const detalleDiaRutina = document.getElementById("detalleDiaRutina");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDetalleDiaRutina();
}

async function cargarDetalleDiaRutina() {
    const parametros = new URLSearchParams(window.location.search);
    const id = parametros.get("id");

    try {
        const diaRutina = await obtenerDiaRutinaPorId(id);
        pintarDetalleDiaRutina(diaRutina);
    } catch (error) {
        mostrarMensaje("No se pudo cargar el día de rutina.", "error");
    }
}

function pintarDetalleDiaRutina(diaRutina) {
    const tituloDia = obtenerTituloDia(diaRutina);
    const nombreRutina = diaRutina.rutina !== null ? diaRutina.rutina.nombre : "Sin rutina";
    const ejercicios = obtenerTextoEjercicios(diaRutina);

    detalleDiaRutina.innerHTML = `
        <h3>${tituloDia}</h3>
        <p><strong>Descripción:</strong> ${diaRutina.descripcion}</p>
        <p><strong>Rutina:</strong> ${nombreRutina}</p>
        <p><strong>Ejercicios:</strong> ${ejercicios}</p>
    `;
}

function obtenerTituloDia(diaRutina) {
    let titulo = `Día ${diaRutina.ordenDia}`;

    if (diaRutina.nombre !== null && diaRutina.nombre !== undefined && diaRutina.nombre.trim() !== "") {
        titulo = `${titulo} - ${diaRutina.nombre}`;
    }

    return titulo;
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