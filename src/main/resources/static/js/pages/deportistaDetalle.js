import { crearNavbar } from "../components/navbar.js";
import { obtenerDeportistaPorId } from "../api/deportistaAPI.js";
import { obtenerRutinas } from "../api/rutinaAPI.js";

const navbar = document.getElementById("navbar");
const detalleDeportista = document.getElementById("detalleDeportista");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDetalleDeportista();
}

async function cargarDetalleDeportista() {
    const parametros = new URLSearchParams(window.location.search);
    const id = parametros.get("id");

    try {
        const deportista = await obtenerDeportistaPorId(id);
        const rutinas = await obtenerRutinas();
        const rutinasAportadas = filtrarRutinasDelDeportista(deportista.id, rutinas);

        pintarDetalleDeportista(deportista, rutinasAportadas);
    } catch (error) {
        mostrarMensaje("No se pudo cargar el deportista.", "error");
    }
}

function filtrarRutinasDelDeportista(deportistaId, rutinas) {
    const rutinasFiltradas = [];

    rutinas.forEach(rutina => {
        if (rutina.deportista !== null && rutina.deportista.id === deportistaId) {
            rutinasFiltradas.push(rutina);
        }
    });

    return rutinasFiltradas;
}

function pintarDetalleDeportista(deportista, rutinasAportadas) {
    const textoRutinas = obtenerTextoRutinasAportadas(rutinasAportadas);

    detalleDeportista.innerHTML = `
        <p><strong>Alias:</strong> ${deportista.nombre}</p>
        <p><strong>Nivel:</strong> ${deportista.nivel}</p>

        <hr>

        <h3>Rutinas aportadas</h3>
        ${textoRutinas}
    `;
}

function obtenerTextoRutinasAportadas(rutinasAportadas) {
    let texto = "<p>Este deportista todavía no ha aportado rutinas.</p>";

    if (rutinasAportadas.length > 0) {
        texto = `
            <ul class="detail-list">
                ${rutinasAportadas.map(rutina => `
                    <li>
                        <a href="rutinaDetalle.html?id=${rutina.id}">${rutina.nombre}</a>
                        <span> — ${rutina.objetivo}</span>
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