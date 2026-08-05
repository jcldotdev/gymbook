export function crearNavbar() {
    return `
        <div class="navbar__content">
            <a class="navbar__brand" href="index.html">
                <span class="navbar__brand-icon">🏋️</span>
                <span class="navbar__brand-text">GB</span>
            </a>

            <div class="navbar__links">
                <a href="index.html">Inicio</a>
                <a href="rutinaLista.html">Rutinas</a>
                <a href="deportistaLista.html">Deportistas</a>
                <a href="ejercicioLista.html">Ejercicios</a>
                <a href="grupoMuscularLista.html">Grupos musculares</a>
            </div>
        </div>
    `;
}