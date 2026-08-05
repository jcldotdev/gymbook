import { crearNavbar } from "../components/navbar.js";
import { crearDiaRutina, asignarEjercicios, obtenerDiasRutina } from "../api/diaRutinaAPI.js";
import { obtenerRutinas } from "../api/rutinaAPI.js";
import { obtenerEjercicios } from "../api/ejercicioAPI.js";

const navbar = document.getElementById("navbar");
const diaRutinaForm = document.getElementById("diaRutinaForm");
const mensaje = document.getElementById("mensaje");
const selectRutina = document.getElementById("rutina");
const ejerciciosDiv = document.getElementById("ejercicios");
const inputOrdenDia = document.getElementById("ordenDia");
const volverRutina = document.getElementById("volverRutina");

let rutinaIdDesdeUrl = null;

document.addEventListener("DOMContentLoaded", iniciarPagina);
diaRutinaForm.addEventListener("submit", guardarDiaRutina);
selectRutina.addEventListener("change", actualizarOrdenDia);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();

    const parametros = new URLSearchParams(window.location.search);
    rutinaIdDesdeUrl = parametros.get("rutinaId");

    await cargarRutinas();
    await cargarEjercicios();

    if (rutinaIdDesdeUrl !== null) {
        selectRutina.value = rutinaIdDesdeUrl;
        selectRutina.disabled = true;
        volverRutina.href = `rutinaDetalle.html?id=${rutinaIdDesdeUrl}`;
    }

    await actualizarOrdenDia();
}

async function cargarRutinas() {
    try {
        const rutinas = await obtenerRutinas();

        rutinas.forEach(rutina => {
            const option = document.createElement("option");
            option.value = rutina.id;
            option.textContent = rutina.nombre;
            selectRutina.appendChild(option);
        });
    } catch (error) {
        mostrarMensaje("No se pudieron cargar las rutinas.", "error");
    }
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

async function actualizarOrdenDia() {
    const rutinaId = selectRutina.value;

    if (rutinaId === "") {
        inputOrdenDia.value = "";
        volverRutina.href = "rutinaLista.html";
    } else {
        try {
            const diasRutina = await obtenerDiasRutina();
            const siguienteOrden = calcularSiguienteOrdenDia(Number(rutinaId), diasRutina);

            inputOrdenDia.value = siguienteOrden;
            volverRutina.href = `rutinaDetalle.html?id=${rutinaId}`;
        } catch (error) {
            mostrarMensaje("No se pudo calcular el número del nuevo día.", "error");
        }
    }
}

function calcularSiguienteOrdenDia(rutinaId, diasRutina) {
    let siguienteOrden = 1;

    diasRutina.forEach(diaRutina => {
        if (
            diaRutina.rutina !== null &&
            diaRutina.rutina.id === rutinaId &&
            diaRutina.ordenDia >= siguienteOrden
        ) {
            siguienteOrden = diaRutina.ordenDia + 1;
        }
    });

    return siguienteOrden;
}

async function guardarDiaRutina(event) {
    event.preventDefault();

    const rutinaId = Number(selectRutina.value);

    const diaRutina = {
        nombre: document.getElementById("nombre").value.trim(),
        ordenDia: Number(inputOrdenDia.value),
        descripcion: document.getElementById("descripcion").value,
        rutina: {
            id: rutinaId
        }
    };

    const ejerciciosIds = obtenerEjerciciosSeleccionados();

    try {
        const diaRutinaCreado = await crearDiaRutina(diaRutina);
        await asignarEjercicios(diaRutinaCreado.id, ejerciciosIds);

        window.location.href = `rutinaDetalle.html?id=${rutinaId}`;
    } catch (error) {
        mostrarMensaje("No se pudo crear el día de rutina.", "error");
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