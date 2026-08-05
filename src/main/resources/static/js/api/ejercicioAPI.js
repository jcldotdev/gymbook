import { fetchApi } from "../utils/apiUtils.js";

export function obtenerEjercicios() {
    return fetchApi("/ejercicios");
}

export function obtenerEjercicioPorId(id) {
    return fetchApi(`/ejercicios/${id}`);
}

export function crearEjercicio(ejercicio) {
    return fetchApi("/ejercicios", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(ejercicio)
    });
}

export function actualizarEjercicio(id, ejercicio) {
    return fetchApi(`/ejercicios/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(ejercicio)
    });
}

export function eliminarEjercicio(id) {
    return fetchApi(`/ejercicios/${id}`, {
        method: "DELETE"
    });
}

export function asignarGruposMusculares(id, gruposMuscularesIds) {
    return fetchApi(`/ejercicios/${id}/grupos-musculares`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(gruposMuscularesIds)
    });
}