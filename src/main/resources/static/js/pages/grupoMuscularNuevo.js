import { crearNavbar } from "../components/navbar.js";
import { crearGrupoMuscular } from "../api/grupoMuscularAPI.js";

const navbar = document.getElementById("navbar");
const grupoMuscularForm = document.getElementById("grupoMuscularForm");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);
grupoMuscularForm.addEventListener("submit", guardarGrupoMuscular);

function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
}

async function guardarGrupoMuscular(event) {
    event.preventDefault();

    const grupoMuscular = {
        nombre: document.getElementById("nombre").value,
        descripcion: document.getElementById("descripcion").value
    };

    try {
        await crearGrupoMuscular(grupoMuscular);
        mostrarMensaje("Grupo muscular creado correctamente.", "success");
        grupoMuscularForm.reset();
    } catch (error) {
        mostrarMensaje("No se pudo crear el grupo muscular.", "error");
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}