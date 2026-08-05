import { fetchApi } from "../utils/apiUtils.js";

export function obtenerDeportistas() {
    return fetchApi("/deportistas");
}

export function obtenerDeportistaPorId(id) {
    return fetchApi(`/deportistas/${id}`);
}

export function crearDeportista(deportista) {
    return fetchApi("/deportistas", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(deportista)
    });
}

export function actualizarDeportista(id, deportista) {
    return fetchApi(`/deportistas/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(deportista)
    });
}

export function eliminarDeportista(id) {
    return fetchApi(`/deportistas/${id}`, {
        method: "DELETE"
    });
}