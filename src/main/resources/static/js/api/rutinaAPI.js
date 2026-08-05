import { fetchApi } from "../utils/apiUtils.js";

export function obtenerRutinas() {
    return fetchApi("/rutinas");
}

export function obtenerRutinaPorId(id) {
    return fetchApi(`/rutinas/${id}`);
}

export function crearRutina(rutina) {
    return fetchApi("/rutinas", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(rutina)
    });
}

export function actualizarRutina(id, rutina) {
    return fetchApi(`/rutinas/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(rutina)
    });
}

export function eliminarRutina(id) {
    return fetchApi(`/rutinas/${id}`, {
        method: "DELETE"
    });
}