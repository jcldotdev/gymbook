import { crearNavbar } from "../components/navbar.js";
import { crearRutina } from "../api/rutinaAPI.js";
import { obtenerDeportistas } from "../api/deportistaAPI.js";

const navbar = document.getElementById("navbar");
const rutinaForm = document.getElementById("rutinaForm");
const mensaje = document.getElementById("mensaje");
const selectAutor = document.getElementById("autor");

document.addEventListener("DOMContentLoaded", iniciarPagina);
rutinaForm.addEventListener("submit", guardarRutina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarAutores();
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

async function guardarRutina(event) {
    event.preventDefault();

    const rutina = {
        nombre: document.getElementById("nombre").value,
        objetivo: document.getElementById("objetivo").value,
        diasSemana: Number(document.getElementById("diasSemana").value),
        deportista: obtenerAutorSeleccionado()
    };

    try {
        const rutinaCreada = await crearRutina(rutina);
        mostrarMensaje("Rutina creada correctamente.", "success");

        setTimeout(() => {
            window.location.href = `rutinaDetalle.html?id=${rutinaCreada.id}`;
        }, 600);
    } catch (error) {
        mostrarMensaje("No se pudo crear la rutina.", "error");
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
