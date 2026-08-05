import { crearNavbar } from "../components/navbar.js";
import { crearDeportista } from "../api/deportistaAPI.js";

const navbar = document.getElementById("navbar");
const deportistaForm = document.getElementById("deportistaForm");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);
deportistaForm.addEventListener("submit", guardarDeportista);

function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
}

async function guardarDeportista(event) {
    event.preventDefault();

    const deportista = {
        nombre: document.getElementById("nombre").value,
        email: document.getElementById("email").value,
        nivel: "Principiante"
    };

    try {
        await crearDeportista(deportista);
        mostrarMensaje("Deportista creado correctamente.", "success");
        deportistaForm.reset();
    } catch (error) {
        mostrarMensaje("No se pudo crear el deportista.", "error");
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}