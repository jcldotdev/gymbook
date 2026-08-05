import { crearNavbar } from "../components/navbar.js";
import { obtenerRutinaPorId, actualizarRutina } from "../api/rutinaAPI.js";
import { obtenerDeportistas } from "../api/deportistaAPI.js";

const navbar = document.getElementById("navbar");
const rutinaForm = document.getElementById("rutinaForm");
const mensaje = document.getElementById("mensaje");
const selectAutor = document.getElementById("autor");
const diasConfiguradosInfo = document.getElementById("diasConfiguradosInfo");

let rutinaId = null;
let diasSemanaActual = 0;

document.addEventListener("DOMContentLoaded", iniciarPagina);
rutinaForm.addEventListener("submit", guardarCambios);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();

    const parametros = new URLSearchParams(window.location.search);
    rutinaId = parametros.get("id");

    if (rutinaId === null || rutinaId === "" || rutinaId === "undefined") {
        mostrarMensaje("No se ha indicado correctamente qué rutina se quiere editar.", "error");
    } else {
        await cargarAutores();
        await cargarRutina();
    }
}

async function cargarAutores() {
    try {
        const deportistas = await obtenerDeportistas();

        selectAutor.innerHTML = `
            <option value="gymbook">GymBook</option>
        `;

        deportistas.forEach(deportista => {
            const option = document.createElement("option");
            option.value = deportista.id;
            option.textContent = deportista.nombre;
            selectAutor.appendChild(option);
        });
    } catch (error) {
        mostrarMensaje("No se pudieron cargar los autores.", "error");
    }
}

async function cargarRutina() {
    try {
        const rutina = await obtenerRutinaPorId(rutinaId);

        diasSemanaActual = rutina.diasSemana;

        document.getElementById("nombre").value = rutina.nombre;
        document.getElementById("objetivo").value = rutina.objetivo;

        diasConfiguradosInfo.textContent = `Esta rutina tiene ${diasSemanaActual} día(s) configurado(s). Para añadir, editar o borrar días, entra en la rutina completa.`;

        if (rutina.deportista !== null) {
            selectAutor.value = rutina.deportista.id;
        } else {
            selectAutor.value = "gymbook";
        }
    } catch (error) {
        mostrarMensaje("No se pudo cargar la rutina con id " + rutinaId + ".", "error");
    }
}

async function guardarCambios(event) {
    event.preventDefault();

    const rutina = {
        nombre: document.getElementById("nombre").value,
        objetivo: document.getElementById("objetivo").value,
        diasSemana: diasSemanaActual,
        deportista: obtenerAutorSeleccionado()
    };

    try {
        await actualizarRutina(rutinaId, rutina);
        window.location.href = `rutinaDetalle.html?id=${rutinaId}`;
    } catch (error) {
        mostrarMensaje("No se pudo actualizar la rutina.", "error");
    }
}

function obtenerAutorSeleccionado() {
    let deportista = null;
    const autorId = selectAutor.value;

    if (autorId !== "gymbook") {
        deportista = {
            id: Number(autorId)
        };
    }

    return deportista;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}
