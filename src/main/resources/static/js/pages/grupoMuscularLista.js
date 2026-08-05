import { crearNavbar } from "../components/navbar.js";
import { obtenerGruposMusculares, eliminarGrupoMuscular } from "../api/grupoMuscularAPI.js";
import { obtenerEjercicios } from "../api/ejercicioAPI.js";

const navbar = document.getElementById("navbar");
const gruposMuscularesBody = document.getElementById("gruposMuscularesBody");
const mensaje = document.getElementById("mensaje");

document.addEventListener("DOMContentLoaded", iniciarPagina);

async function iniciarPagina() {
    navbar.innerHTML = crearNavbar();
    await cargarGruposMusculares();
}

async function cargarGruposMusculares() {
    try {
        const gruposMusculares = await obtenerGruposMusculares();
        const ejercicios = await obtenerEjercicios();

        pintarGruposMusculares(gruposMusculares, ejercicios);
    } catch (error) {
        mostrarMensaje("No se pudieron cargar los grupos musculares.", "error");
    }
}

function pintarGruposMusculares(gruposMusculares, ejercicios) {
    gruposMuscularesBody.innerHTML = "";

    if (gruposMusculares.length === 0) {
        gruposMuscularesBody.innerHTML = `
            <tr>
                <td colspan="3">No hay grupos musculares registrados.</td>
            </tr>
        `;
    } else {
        gruposMusculares.forEach(grupoMuscular => {
            const fila = document.createElement("tr");
            const totalEjercicios = contarEjerciciosDelGrupo(grupoMuscular.id, ejercicios);

            fila.innerHTML = `
                <td>${grupoMuscular.nombre}</td>
                <td>${totalEjercicios}</td>
                <td>
                    <div class="actions">
                        <a class="button button--secondary" href="grupoMuscularDetalle.html?id=${grupoMuscular.id}">Ver</a>
                        <button class="button button--danger" data-id="${grupoMuscular.id}">Borrar</button>
                    </div>
                </td>
            `;

            gruposMuscularesBody.appendChild(fila);
        });

        prepararBotonesBorrar();
    }
}

function contarEjerciciosDelGrupo(grupoMuscularId, ejercicios) {
    let total = 0;

    ejercicios.forEach(ejercicio => {
        if (ejercicio.gruposMusculares !== null) {
            ejercicio.gruposMusculares.forEach(grupo => {
                if (grupo.id === grupoMuscularId) {
                    total++;
                }
            });
        }
    });

    return total;
}

function prepararBotonesBorrar() {
    const botonesBorrar = document.querySelectorAll(".button--danger");

    botonesBorrar.forEach(boton => {
        boton.addEventListener("click", async () => {
            const id = boton.dataset.id;
            await borrarGrupoMuscular(id);
        });
    });
}

async function borrarGrupoMuscular(id) {
    const confirmar = confirm("¿Seguro que quieres borrar este grupo muscular?");

    if (confirmar) {
        try {
            await eliminarGrupoMuscular(id);
            mostrarMensaje("Grupo muscular borrado correctamente.", "success");
            await cargarGruposMusculares();
        } catch (error) {
            mostrarMensaje("No se puede borrar este grupo muscular porque puede estar asignado a ejercicios.", "error");
        }
    }
}

function mostrarMensaje(texto, tipo) {
    mensaje.textContent = texto;
    mensaje.className = "message message--" + tipo;
}