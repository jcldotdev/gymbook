import { crearNavbar } from "../components/navbar.js";
import { obtenerRutinas, eliminarRutina } from "../api/rutinaAPI.js";

const navbar = document.getElementById("navbar");
const rutinasBody = document.getElementById("rutinasBody");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarRutinas();
}

async function cargarRutinas() {
    try {
        const rutinas = await obtenerRutinas();
        pintarRutinas(rutinas);
    } catch (error) {
        mostrarMensaje("No se pudieron cargar las rutinas.", "error");
    }
}

function pintarRutinas(rutinas) {
    rutinasBody.innerHTML = "";

    if (rutinas.length === 0) {
        rutinasBody.innerHTML = `
            <tr>
                <td colspan="5">No hay rutinas registradas.</td>
            </tr>
        `;
    } else {
        rutinas.forEach(rutina => {
            const fila = document.createElement("tr");
            const autor = obtenerAutorRutina(rutina);

            fila.innerHTML = `
                <td>${rutina.nombre}</td>
                <td>${rutina.objetivo}</td>
                <td>${rutina.diasSemana}</td>
                <td>${autor}</td>
                <td>
                    <div class="actions">
                        <a class="button button--secondary" href="rutinaDetalle.html?id=${rutina.id}">Ver rutina</a>
                        <button class="button button--danger" data-id="${rutina.id}">Borrar</button>
                    </div>
                </td>
            `;

            rutinasBody.appendChild(fila);
        });

        prepararBotonesBorrar();
    }
}

function obtenerAutorRutina(rutina) {
    let autor = "GymBook";

    if (rutina.deportista !== null) {
        autor = rutina.deportista.nombre;
    }

    return autor;
}

function prepararBotonesBorrar() {
    const botonesBorrar = document.querySelectorAll(".button--danger");

    botonesBorrar.forEach(boton => {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            await borrarRutina(id);
        });
    });
}

async function borrarRutina(id) {
    const confirmar = confirm("¿Seguro que quieres borrar esta rutina?");

    if (confirmar) {
        try {
            await eliminarRutina(id);
            mostrarMensaje("Rutina borrada correctamente.", "success");
            await cargarRutinas();
        } catch (error) {
            mostrarMensaje("No se pudo borrar la rutina.", "error");
        }
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}