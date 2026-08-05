import { crearNavbar } from "../components/navbar.js";
import { obtenerEjercicioPorId } from "../api/ejercicioAPI.js";

const navbar = document.getElementById("navbar");
const detalleEjercicio = document.getElementById("detalleEjercicio");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDetalleEjercicio();
}

async function cargarDetalleEjercicio() {
    const parametros = new URLSearchParams(window.location.search);
    const id = parametros.get("id");

    try {
        const ejercicio = await obtenerEjercicioPorId(id);
        pintarDetalleEjercicio(ejercicio);
    } catch (error) {
        mostrarMensaje("No se pudo cargar el ejercicio.", "error");
    }
}

function pintarDetalleEjercicio(ejercicio) {
    const gruposMusculares = obtenerTextoGruposMusculares(ejercicio);

    detalleEjercicio.innerHTML = `
        <p><strong>Nombre:</strong> ${ejercicio.nombre}</p>
        <p><strong>Descripción:</strong> ${ejercicio.descripcion}</p>
        <p><strong>Tipo:</strong> ${ejercicio.tipo}</p>
        <p><strong>Dificultad:</strong> ${ejercicio.dificultad}</p>
        <p><strong>Grupos musculares:</strong> ${gruposMusculares}</p>

        <div class="actions actions--wrap">
            <a class="button button--secondary" href="ejercicioEditar.html?id=${ejercicio.id}">Editar ejercicio</a>
        </div>
    `;
}

function obtenerTextoGruposMusculares(ejercicio) {
    let texto = "Sin grupos musculares asignados";

    if (ejercicio.gruposMusculares !== null && ejercicio.gruposMusculares.length > 0) {
        texto = ejercicio.gruposMusculares.map(grupo => grupo.nombre).join(", ");
    }

    return texto;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}