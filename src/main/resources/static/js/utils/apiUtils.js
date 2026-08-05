import { API_CONFIG } from "../config/apiConfig.js";

export async function fetchApi(ruta, opciones = {}) {
    const respuesta = await fetch(`${API_CONFIG.baseURL}${ruta}`, opciones);

    if (!respuesta.ok) {
        throw new Error("Error HTTP: " + respuesta.status);
    }

    if (respuesta.status === 204) {
        return null;
    }

    return await respuesta.json();
}