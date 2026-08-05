import { crearNavbar } from "../components/navbar.js";
import { obtenerEjercicios, eliminarEjercicio } from "../api/ejercicioAPI.js";

const navbar = document.getElementById("navbar");
const ejerciciosBody = document.getElementById("ejerciciosBody");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarEjercicios();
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
    ejerciciosBody.innerHTML = "";

    if (ejercicios.length === 0) {
        ejerciciosBody.innerHTML = `
            <tr>
                <td colspan="3">No hay ejercicios registrados.</td>
            </tr>
        `;
    } else {
        ejercicios.forEach(ejercicio => {
            const fila = document.createElement("tr");
            const gruposMusculares = obtenerTextoGruposMusculares(ejercicio);

            fila.innerHTML = `
                <td>${ejercicio.nombre}</td>
                <td>${gruposMusculares}</td>
                <td>
                    <div class="actions">
                        <a class="button button--secondary" href="ejercicioDetalle.html?id=${ejercicio.id}">Ver</a>
                        <button class="button button--danger" data-id="${ejercicio.id}">Borrar</button>
                    </div>
                </td>
            `;

            ejerciciosBody.appendChild(fila);
        });

        prepararBotonesBorrar();
    }
}

function obtenerTextoGruposMusculares(ejercicio) {
    let texto = "Sin grupos musculares";

    if (ejercicio.gruposMusculares !== null && ejercicio.gruposMusculares.length > 0) {
        texto = ejercicio.gruposMusculares.map(grupo => grupo.nombre).join(", ");
    }

    return texto;
}

function prepararBotonesBorrar() {
    const botonesBorrar = document.querySelectorAll(".button--danger");

    botonesBorrar.forEach(boton => {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            await borrarEjercicio(id);
        });
    });
}

async function borrarEjercicio(id) {
    const confirmar = confirm("¿Seguro que quieres borrar este ejercicio?");

    if (confirmar) {
        try {
            await eliminarEjercicio(id);
            mostrarMensaje("Ejercicio borrado correctamente.", "success");
            await cargarEjercicios();
        } catch (error) {
            mostrarMensaje("No se pudo borrar el ejercicio.", "error");
        }
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}