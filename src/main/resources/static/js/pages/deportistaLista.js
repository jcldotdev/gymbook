import { crearNavbar } from "../components/navbar.js";
import { obtenerDeportistas } from "../api/deportistaAPI.js";
import { obtenerRutinas } from "../api/rutinaAPI.js";

const navbar = document.getElementById("navbar");
const deportistasBody = document.getElementById("deportistasBody");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDeportistas();
}

async function cargarDeportistas() {
    try {
        const deportistas = await obtenerDeportistas();
        const rutinas = await obtenerRutinas();
        const deportistasOrdenados = ordenarDeportistasPorRutinas(deportistas, rutinas);

        pintarDeportistas(deportistasOrdenados, rutinas);
    } catch (error) {
        mostrarMensaje("No se pudieron cargar los deportistas.", "error");
    }
}

function ordenarDeportistasPorRutinas(deportistas, rutinas) {
    return deportistas.sort((deportistaA, deportistaB) => {
        const rutinasA = contarRutinasAportadas(deportistaA.id, rutinas);
        const rutinasB = contarRutinasAportadas(deportistaB.id, rutinas);

        return rutinasB - rutinasA;
    });
}

function pintarDeportistas(deportistas, rutinas) {
    deportistasBody.innerHTML = "";

    if (deportistas.length === 0) {
        deportistasBody.innerHTML = `
            <tr>
                <td colspan="3">No hay deportistas registrados.</td>
            </tr>
        `;
    } else {
        deportistas.forEach(deportista => {
            const fila = document.createElement("tr");
            const totalRutinas = contarRutinasAportadas(deportista.id, rutinas);

            fila.innerHTML = `
                <td>${deportista.nombre}</td>
                <td>${totalRutinas}</td>
                <td>
                    <div class="actions">
                        <a class="button button--secondary" href="deportistaDetalle.html?id=${deportista.id}">Ver aportaciones</a>
                        <a class="button button--secondary" href="deportistaEditar.html?id=${deportista.id}">Editar</a>
                    </div>
                </td>
            `;

            deportistasBody.appendChild(fila);
        });
    }
}

function contarRutinasAportadas(deportistaId, rutinas) {
    let total = 0;

    rutinas.forEach(rutina => {
        if (rutina.deportista !== null && rutina.deportista.id === deportistaId) {
            total++;
        }
    });

    return total;
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}