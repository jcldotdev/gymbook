import { crearNavbar } from "../components/navbar.js";
import { obtenerDeportistaPorId, actualizarDeportista, eliminarDeportista } from "../api/deportistaAPI.js";

const navbar = document.getElementById("navbar");
const deportistaForm = document.getElementById("deportistaForm");
const mensaje = document.getElementById("mensaje");
const nivelInfo = document.getElementById("nivelInfo");
const botonBorrar = document.getElementById("botonBorrar");

let deportistaId = null;
let nivelActual = "Principiante";

document.addEventListener("DOMContentLoaded", iniciarPagina);
deportistaForm.addEventListener("submit", guardarCambios);
botonBorrar.addEventListener("click", borrarDeportista);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();

    const parametros = new URLSearchParams(window.location.search);
    deportistaId = parametros.get("id");

    await cargarDeportista();
}

async function cargarDeportista() {
    try {
        const deportista = await obtenerDeportistaPorId(deportistaId);

        nivelActual = deportista.nivel;

        document.getElementById("nombre").value = deportista.nombre;
        document.getElementById("email").value = deportista.email;
        nivelInfo.textContent = nivelActual;
    } catch (error) {
        mostrarMensaje("No se pudo cargar el deportista.", "error");
    }
}

async function guardarCambios(event) {
    event.preventDefault();

    const deportista = {
        nombre: document.getElementById("nombre").value,
        email: document.getElementById("email").value,
        nivel: nivelActual
    };

    try {
        await actualizarDeportista(deportistaId, deportista);
        mostrarMensaje("Deportista actualizado correctamente.", "success");
    } catch (error) {
        mostrarMensaje("No se pudo actualizar el deportista.", "error");
    }
}

async function borrarDeportista() {
    const confirmar = confirm("¿Seguro que quieres borrar este deportista? Sus rutinas pasarán a ser de GymBook.");

    if (confirmar) {
        try {
            await eliminarDeportista(deportistaId);
            window.location.href = "deportistaLista.html";
        } catch (error) {
            mostrarMensaje("No se pudo borrar el deportista.", "error");
        }
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}