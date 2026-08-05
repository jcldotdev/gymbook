import { crearNavbar } from "../components/navbar.js";
import { crearEjercicio, asignarGruposMusculares } from "../api/ejercicioAPI.js";
import { obtenerGruposMusculares } from "../api/grupoMuscularAPI.js";

const navbar = document.getElementById("navbar");
const ejercicioForm = document.getElementById("ejercicioForm");
const mensaje = document.getElementById("mensaje");
const gruposMuscularesDiv = document.getElementById("gruposMusculares");

document.addEventListener("DOMContentLoaded", iniciarPagina);
ejercicioForm.addEventListener("submit", guardarEjercicio);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarGruposMusculares();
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

    gruposMusculares.forEach(grupoMuscular => {
        const label = document.createElement("label");
        label.className = "checkbox-item";

        label.innerHTML = `
            <input type="checkbox" value="${grupoMuscular.id}">
            <span>${grupoMuscular.nombre}</span>
        `;

        gruposMuscularesDiv.appendChild(label);
    });
}

async function guardarEjercicio(event) {
    event.preventDefault();

    const ejercicio = {
        nombre: document.getElementById("nombre").value,
        descripcion: document.getElementById("descripcion").value,
        tipo: document.getElementById("tipo").value,
        dificultad: document.getElementById("dificultad").value
    };

    const gruposMuscularesIds = obtenerGruposSeleccionados();

    try {
        const ejercicioCreado = await crearEjercicio(ejercicio);
        await asignarGruposMusculares(ejercicioCreado.id, gruposMuscularesIds);

        mostrarMensaje("Ejercicio creado correctamente.", "success");
        ejercicioForm.reset();
        desmarcarGruposMusculares();
    } catch (error) {
        mostrarMensaje("No se pudo crear el ejercicio.", "error");
    }
}

function obtenerGruposSeleccionados() {
    const checkboxes = gruposMuscularesDiv.querySelectorAll("input[type='checkbox']");
    const gruposMuscularesIds = [];

    checkboxes.forEach(checkbox => {
        if (checkbox.checked) {
            gruposMuscularesIds.push(Number(checkbox.value));
        }
    });

    return gruposMuscularesIds;
}

function desmarcarGruposMusculares() {
    const checkboxes = gruposMuscularesDiv.querySelectorAll("input[type='checkbox']");

    checkboxes.forEach(checkbox => {
        checkbox.checked = false;
    });
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}