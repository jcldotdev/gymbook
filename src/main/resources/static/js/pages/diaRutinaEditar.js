import { crearNavbar } from "../components/navbar.js";
import { obtenerDiaRutinaPorId, actualizarDiaRutina, asignarEjercicios } from "../api/diaRutinaAPI.js";
import { obtenerEjercicios } from "../api/ejercicioAPI.js";

const navbar = document.getElementById("navbar");
const diaRutinaForm = document.getElementById("diaRutinaForm");
const mensaje = document.getElementById("mensaje");
const ejerciciosDiv = document.getElementById("ejercicios");
const ordenDiaInfo = document.getElementById("ordenDiaInfo");
const rutinaInfo = document.getElementById("rutinaInfo");
const volverRutina = document.getElementById("volverRutina");

let diaRutinaId = null;
let ordenDiaActual = null;
let rutinaActual = null;

document.addEventListener("DOMContentLoaded", iniciarPagina);
diaRutinaForm.addEventListener("submit", guardarCambios);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();

    const parametros = new URLSearchParams(window.location.search);
    diaRutinaId = parametros.get("id");

    await cargarEjercicios();
    await cargarDiaRutina();
}

async function cargarEjercicios() {
    try {
        const ejercicios = await obtenerEjercicios();
        pintarEjercicios(ejercicios);
    } catch (error) {
        mostrarMensaje("No se pudieron cargar los ejercicios.", "error");
    }
}

function pintarEjercicios(ejercicios) {
    ejerciciosDiv.innerHTML = "";

    ejercicios.forEach(ejercicio => {
        const label = document.createElement("label");
        label.className = "checkbox-item";

        label.innerHTML = `
            <input type="checkbox" value="${ejercicio.id}">
            <span>${ejercicio.nombre}</span>
        `;

        ejerciciosDiv.appendChild(label);
    });
}

async function cargarDiaRutina() {
    try {
        const diaRutina = await obtenerDiaRutinaPorId(diaRutinaId);

        ordenDiaActual = diaRutina.ordenDia;
        rutinaActual = diaRutina.rutina;

        ordenDiaInfo.textContent = `Día ${ordenDiaActual}`;

        if (rutinaActual !== null) {
            rutinaInfo.textContent = rutinaActual.nombre;
            volverRutina.href = `rutinaDetalle.html?id=${rutinaActual.id}`;
        } else {
            rutinaInfo.textContent = "Sin rutina asociada";
            volverRutina.href = "rutinaLista.html";
        }

        document.getElementById("nombre").value = diaRutina.nombre || "";
        document.getElementById("descripcion").value = diaRutina.descripcion;

        marcarEjercicios(diaRutina);
    } catch (error) {
        mostrarMensaje("No se pudo cargar el día de rutina.", "error");
    }
}

function marcarEjercicios(diaRutina) {
    const checkboxes = ejerciciosDiv.querySelectorAll("input[type='checkbox']");
    const ejerciciosAsignadosIds = [];

    if (diaRutina.ejercicios !== null) {
        diaRutina.ejercicios.forEach(ejercicio => {
            ejerciciosAsignadosIds.push(ejercicio.id);
        });
    }

    checkboxes.forEach(checkbox => {
        checkbox.checked = ejerciciosAsignadosIds.includes(Number(checkbox.value));
    });
}

async function guardarCambios(event) {
    event.preventDefault();

    const diaRutina = {
        nombre: document.getElementById("nombre").value.trim(),
        ordenDia: ordenDiaActual,
        descripcion: document.getElementById("descripcion").value,
        rutina: rutinaActual
    };

    const ejerciciosIds = obtenerEjerciciosSeleccionados();

    try {
        await actualizarDiaRutina(diaRutinaId, diaRutina);
        await asignarEjercicios(diaRutinaId, ejerciciosIds);

        mostrarMensaje("Día de rutina actualizado correctamente.", "success");

        if (rutinaActual !== null) {
            setTimeout(() => {
                window.location.href = `rutinaDetalle.html?id=${rutinaActual.id}`;
            }, 600);
        }
    } catch (error) {
        mostrarMensaje("No se pudo actualizar el día de rutina.", "error");
    }
}

function obtenerEjerciciosSeleccionados() {
    const checkboxes = ejerciciosDiv.querySelectorAll("input[type='checkbox']");
    const ejerciciosIds = [];

    checkboxes.forEach(checkbox => {
        if (checkbox.checked) {
            ejerciciosIds.push(Number(checkbox.value));
        }
    });

    return ejerciciosIds;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}