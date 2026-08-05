import { crearNavbar } from "../components/navbar.js";
import { obtenerGrupoMuscularPorId } from "../api/grupoMuscularAPI.js";
import { obtenerEjercicios } from "../api/ejercicioAPI.js";

const navbar = document.getElementById("navbar");
const detalleGrupoMuscular = document.getElementById("detalleGrupoMuscular");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDetalleGrupoMuscular();
}

async function cargarDetalleGrupoMuscular() {
    const parametros = new URLSearchParams(window.location.search);
    const id = parametros.get("id");

    try {
        const grupoMuscular = await obtenerGrupoMuscularPorId(id);
        const ejercicios = await obtenerEjercicios();
        const ejerciciosDelGrupo = filtrarEjerciciosDelGrupo(grupoMuscular.id, ejercicios);

        pintarDetalleGrupoMuscular(grupoMuscular, ejerciciosDelGrupo);
    } catch (error) {
        mostrarMensaje("No se pudo cargar el grupo muscular.", "error");
    }
}

function filtrarEjerciciosDelGrupo(grupoMuscularId, ejercicios) {
    const ejerciciosFiltrados = [];

    ejercicios.forEach(ejercicio => {
        if (ejercicio.gruposMusculares !== null) {
            ejercicio.gruposMusculares.forEach(grupo => {
                if (grupo.id === grupoMuscularId) {
                    ejerciciosFiltrados.push(ejercicio);
                }
            });
        }
    });

    return ejerciciosFiltrados;
}

function pintarDetalleGrupoMuscular(grupoMuscular, ejerciciosDelGrupo) {
    const textoEjercicios = obtenerTextoEjercicios(ejerciciosDelGrupo);

    detalleGrupoMuscular.innerHTML = `
        <p><strong>Nombre:</strong> ${grupoMuscular.nombre}</p>
        <p><strong>Descripción:</strong> ${grupoMuscular.descripcion}</p>

        <hr>

        <h3>Ejercicios asociados</h3>
        ${textoEjercicios}

        <div class="actions actions--wrap">
            <a class="button button--secondary" href="grupoMuscularEditar.html?id=${grupoMuscular.id}">Editar grupo</a>
        </div>
    `;
}

function obtenerTextoEjercicios(ejerciciosDelGrupo) {
    let texto = "<p>No hay ejercicios asociados a este grupo muscular.</p>";

    if (ejerciciosDelGrupo.length > 0) {
        texto = `
            <ul class="detail-list">
                ${ejerciciosDelGrupo.map(ejercicio => `
                    <li>
                        <a href="ejercicioDetalle.html?id=${ejercicio.id}">${ejercicio.nombre}</a>
                        <span> — ${ejercicio.tipo}</span>
                    </li>
                `).join("")}
            </ul>
        `;
    }

    return texto;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}