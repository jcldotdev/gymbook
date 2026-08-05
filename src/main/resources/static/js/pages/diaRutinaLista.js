import { crearNavbar } from "../components/navbar.js";
import { obtenerDiasRutina, eliminarDiaRutina } from "../api/diaRutinaAPI.js";

const navbar = document.getElementById("navbar");
const diasRutinaBody = document.getElementById("diasRutinaBody");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarDiasRutina();
}

async function cargarDiasRutina() {
    try {
        const diasRutina = await obtenerDiasRutina();
        pintarDiasRutina(diasRutina);
    } catch (error) {
        mostrarMensaje("No se pudieron cargar los días de rutina.", "error");
    }
}

function pintarDiasRutina(diasRutina) {
    diasRutinaBody.innerHTML = "";

    if (diasRutina.length === 0) {
        diasRutinaBody.innerHTML = `
            <tr>
                <td colspan="4">No hay días de rutina registrados.</td>
            </tr>
        `;
    } else {
        diasRutina.forEach(diaRutina => {
            const fila = document.createElement("tr");

            const tituloDia = obtenerTituloDia(diaRutina);
            const nombreRutina = diaRutina.rutina !== null ? diaRutina.rutina.nombre : "Sin rutina";
            const ejercicios = obtenerTextoEjercicios(diaRutina);

            fila.innerHTML = `
                <td>${tituloDia}</td>
                <td>${nombreRutina}</td>
                <td>${ejercicios}</td>
                <td>
                    <div class="actions">
                        <a class="button button--secondary" href="diaRutinaDetalle.html?id=${diaRutina.id}">Ver</a>
                        <a class="button button--secondary" href="diaRutinaEditar.html?id=${diaRutina.id}">Editar</a>
                        <button class="button button--danger" data-id="${diaRutina.id}">Borrar</button>
                    </div>
                </td>
            `;

            diasRutinaBody.appendChild(fila);
        });

        prepararBotonesBorrar();
    }
}

function obtenerTituloDia(diaRutina) {
    let titulo = `Día ${diaRutina.ordenDia}`;

    if (diaRutina.nombre !== null && diaRutina.nombre !== undefined && diaRutina.nombre.trim() !== "") {
        titulo = `${titulo} - ${diaRutina.nombre}`;
    }

    return titulo;
}

function obtenerTextoEjercicios(diaRutina) {
    let texto = "Sin ejercicios";

    if (diaRutina.ejercicios !== null && diaRutina.ejercicios.length > 0) {
        texto = diaRutina.ejercicios.map(ejercicio => ejercicio.nombre).join(", ");
    }

    return texto;
}

function prepararBotonesBorrar() {
    const botonesBorrar = document.querySelectorAll(".button--danger");

    botonesBorrar.forEach(boton => {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            await borrarDiaRutina(id);
        });
    });
}

async function borrarDiaRutina(id) {
    const confirmar = confirm("¿Seguro que quieres borrar este día de rutina?");

    if (confirmar) {
        try {
            await eliminarDiaRutina(id);
            mostrarMensaje("Día de rutina borrado correctamente.", "success");
            await cargarDiasRutina();
        } catch (error) {
            mostrarMensaje("No se pudo borrar el día de rutina.", "error");
        }
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}