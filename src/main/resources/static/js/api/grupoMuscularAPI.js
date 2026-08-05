import { fetchApi } from "../utils/apiUtils.js";

export function obtenerGruposMusculares() {
    return fetchApi("/grupos-musculares");
}

export function obtenerGrupoMuscularPorId(id) {
    return fetchApi(`/grupos-musculares/${id}`);
}

export function crearGrupoMuscular(grupoMuscular) {
    return fetchApi("/grupos-musculares", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(grupoMuscular)
    });
}

export function actualizarGrupoMuscular(id, grupoMuscular) {
    return fetchApi(`/grupos-musculares/${id}`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json"
        },
        body: JSON.stringify(grupoMuscular)
    });
}

export function eliminarGrupoMuscular(id) {
    return fetchApi(`/grupos-musculares/${id}`, {
        method: "DELETE"
    });
}