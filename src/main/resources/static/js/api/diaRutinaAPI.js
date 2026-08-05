import { fetchApi } from "../utils/apiUtils.js";

export function obtenerDiasRutina() {
    return fetchApi("/dias-rutina");
}

export function obtenerDiaRutinaPorId(id) {
    return fetchApi(`/dias-rutina/${id}`);
}

export function crearDiaRutina(diaRutina) {
    return fetchApi("/dias-rutina", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(diaRutina)
    });
}

export function actualizarDiaRutina(id, diaRutina) {
    return fetchApi(`/dias-rutina/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(diaRutina)
    });
}

export function eliminarDiaRutina(id) {
    return fetchApi(`/dias-rutina/${id}`, {
        method: "DELETE"
    });
}

export function asignarEjercicios(id, ejerciciosIds) {
    return fetchApi(`/dias-rutina/${id}/ejercicios`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(ejerciciosIds)
    });
}