import { crearNavbar } from "../components/navbar.js";
import { obtenerGrupoMuscularPorId, actualizarGrupoMuscular } from "../api/grupoMuscularAPI.js";

const navbar = document.getElementById("navbar");
const grupoMuscularForm = document.getElementById("grupoMuscularForm");
const mensaje = document.getElementById("mensaje");

let grupoMuscularId = null;

document.addEventListener("DOMContentLoaded", iniciarPagina);
grupoMuscularForm.addEventListener("submit", guardarCambios);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();

    const parametros = new URLSearchParams(window.location.search);
    grupoMuscularId = parametros.get("id");

    await cargarGrupoMuscular();
}

async function cargarGrupoMuscular() {
    try {
        const grupoMuscular = await obtenerGrupoMuscularPorId(grupoMuscularId);

        document.getElementById("nombre").value = grupoMuscular.nombre;
        document.getElementById("descripcion").value = grupoMuscular.descripcion;
    } catch (error) {
        mostrarMensaje("No se pudo cargar el grupo muscular.", "error");
    }
}

async function guardarCambios(event) {
    event.preventDefault();

    const grupoMuscular = {
        nombre: document.getElementById("nombre").value,
        descripcion: document.getElementById("descripcion").value
    };

    try {
        await actualizarGrupoMuscular(grupoMuscularId, grupoMuscular);
        window.location.href = `grupoMuscularDetalle.html?id=${grupoMuscularId}`;
    } catch (error) {
        mostrarMensaje("No se pudo actualizar el grupo muscular.", "error");
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}