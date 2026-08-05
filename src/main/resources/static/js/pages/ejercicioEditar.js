import { crearNavbar } from "../components/navbar.js";
import { obtenerEjercicioPorId, actualizarEjercicio, asignarGruposMusculares } from "../api/ejercicioAPI.js";
import { obtenerGruposMusculares } from "../api/grupoMuscularAPI.js";

const navbar = document.getElementById("navbar");
const ejercicioForm = document.getElementById("ejercicioForm");
const mensaje = document.getElementById("mensaje");
const gruposMuscularesDiv = document.getElementById("gruposMusculares");

let ejercicioId = null;

document.addEventListener("DOMContentLoaded", iniciarPagina);
ejercicioForm.addEventListener("submit", guardarCambios);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();

    const parametros = new URLSearchParams(window.location.search);
    ejercicioId = parametros.get("id");

    await cargarGruposMusculares();
    await cargarEjercicio();
}

async function cargarGruposMusculares() {
    try {
        const gruposMusculares = await obtenerGruposMusculares();
        pintarGruposMusculares(gruposMusculares);
    } catch (error) {
        mostrarMensaje("No se pudieron cargar los grupos musculares.", "error");
    }
}

function pintarGruposMusculares(gruposMusculares) {
    gruposMuscularesDiv.innerHTML = "";

    gruposMusculares.forEach(grupo => {
        const label = document.createElement("label");
        label.className = "checkbox-item";

        label.innerHTML = `
            <input type="checkbox" value="${grupo.id}">
            <span>${grupo.nombre}</span>
        `;

        gruposMuscularesDiv.appendChild(label);
    });
}

async function cargarEjercicio() {
    try {
        const ejercicio = await obtenerEjercicioPorId(ejercicioId);

        document.getElementById("nombre").value = ejercicio.nombre;
        document.getElementById("descripcion").value = ejercicio.descripcion;
        document.getElementById("tipo").value = ejercicio.tipo;
        document.getElementById("dificultad").value = ejercicio.dificultad;

        marcarGruposMusculares(ejercicio);
    } catch (error) {
        mostrarMensaje("No se pudo cargar el ejercicio.", "error");
    }
}

function marcarGruposMusculares(ejercicio) {
    const checkboxes = gruposMuscularesDiv.querySelectorAll("input[type='checkbox']");
    const gruposAsignadosIds = [];

    if (ejercicio.gruposMusculares !== null) {
        ejercicio.gruposMusculares.forEach(grupo => {
            gruposAsignadosIds.push(grupo.id);
        });
    }

    checkboxes.forEach(checkbox => {
        checkbox.checked = gruposAsignadosIds.includes(Number(checkbox.value));
    });
}

async function guardarCambios(event) {
    event.preventDefault();

    const ejercicio = {
        nombre: document.getElementById("nombre").value,
        descripcion: document.getElementById("descripcion").value,
        tipo: document.getElementById("tipo").value,
        dificultad: document.getElementById("dificultad").value
    };

    const gruposIds = obtenerGruposSeleccionados();

    try {
        await actualizarEjercicio(ejercicioId, ejercicio);
        await asignarGruposMusculares(ejercicioId, gruposIds);

        window.location.href = `ejercicioDetalle.html?id=${ejercicioId}`;
    } catch (error) {
        mostrarMensaje("No se pudo actualizar el ejercicio.", "error");
    }
}

function obtenerGruposSeleccionados() {
    const checkboxes = gruposMuscularesDiv.querySelectorAll("input[type='checkbox']");
    const gruposIds = [];

    checkboxes.forEach(checkbox => {
        if (checkbox.checked) {
            gruposIds.push(Number(checkbox.value));
        }
    });

    return gruposIds;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}